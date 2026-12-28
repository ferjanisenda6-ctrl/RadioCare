package Service;

import DAO.ExamenDao;
import DAO.ManipulateurDao;
import DAO.MedecinDao;
import DAO.PatientDao;
import DAO.RdvDao;
import DAO.SalleDao;
import Entity.EquipementImagerie;
import Entity.Examen;
import Entity.RendezVous;
import Entity.SalleRadiologie;
import Entity.enums.StatutEquip;
import Entity.enums.StatutRDV;
import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;
import util.IdGenerator;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RendezVousService implements CRUDService<RendezVous> {
    private final RdvDao rdvDao;
    private final ConflitService conflitService;
    private final EquipementService equipementService;
    private final FactureService factureService;
    private final PatientDao patientDao;
    private final MedecinDao medecinDao;
    private final ManipulateurDao manipulateurDao;
    private final SalleDao salleDao;
    private final ExamenDao examenDao;

    public RendezVousService(RdvDao rdvDao, ConflitService conflitService,
            EquipementService equipementService, FactureService factureService,
            PatientDao patientDao, MedecinDao medecinDao, ManipulateurDao manipulateurDao,
            SalleDao salleDao, ExamenDao examenDao) {
        this.rdvDao = rdvDao;
        this.conflitService = conflitService;
        this.equipementService = equipementService;
        this.factureService = factureService;
        this.patientDao = patientDao;
        this.medecinDao = medecinDao;
        this.manipulateurDao = manipulateurDao;
        this.salleDao = salleDao;
        this.examenDao = examenDao;
    }

    public void planifier(RendezVous rdv) throws ValidationException, EntiteIntrouvableException, ConflitException {
        if (rdv == null) {
            throw new ValidationException("Le rendez-vous est obligatoire");
        }
        String id=IdGenerator.genererIdString("RDV",rdvDao.findAll(),RendezVous::getID_RDV);
        rdv.setID_RDV(id);
        validerIds(rdv);
        if (rdv.getDate() == null || rdv.getDate().isBefore(LocalDate.now())) {
            throw new ValidationException("La date du rendez-vous ne doit pas être passee.");
        }
        Examen examen = examenDao.findById(rdv.getID_Examen());
        if(examen ==null)
            throw new EntiteIntrouvableException("l'examen associe au rendez vous est introuvable");

        if (rdv.getDureeMinutes() <= 0) {
            rdv.setDureeMinutes(examen.getDureeMinutes());
        }
        if (rdv.getDureeMinutes() <= 0) {
            throw new ValidationException("La duree du rendez-vous doit être superieure à zero.");
        }
        rdv.setStatut(StatutRDV.PLANIFIEE);
        conflitService.verifier(rdv);
        rdvDao.save(rdv);
    }

    @Override
    public void ajouter(RendezVous rdv) throws ValidationException, EntiteIntrouvableException, ConflitException {
        planifier(rdv);
    }

    @Override
    public RendezVous rechercher(String id)throws EntiteIntrouvableException {
        RendezVous rdv = rdvDao.findById(id);
        if (rdv == null) throw new EntiteIntrouvableException("Le rendez-vous est introuvable : " + id);
        return rdv;
    }

    @Override
    public List<RendezVous> lister() {
        return rdvDao.findAll();
    }

    @Override
    public void supprimer(String id)
            throws EntiteIntrouvableException, ValidationException {
        RendezVous rdv = rechercher(id);
        if (rdv.getStatut() != StatutRDV.PLANIFIEE
                && rdv.getStatut() != StatutRDV.ANNULE) {
            throw new ValidationException(
                    "Seul un rendez-vous planifie ou annule peut etre supprime");
        }
        if (!rdvDao.delete(id)) {
            throw new EntiteIntrouvableException(
                    "Impossible de supprimer le rendez-vous " + id);
        }
    }

    @Override
    public void modifier(String id,RendezVous rdv) throws ValidationException, EntiteIntrouvableException, ConflitException {
        RendezVous ancien = rdvDao.findById(rdv.getID_RDV());
        if (ancien == null) throw new EntiteIntrouvableException("Le rendez-vous est introuvable.");
        if (ancien.getStatut() != StatutRDV.PLANIFIEE) {
            throw new ValidationException("Seul un rendez-vous planifie peut être modifie.");
        }
        validerIds(rdv);
        conflitService.verifier(rdv);
        rdvDao.update(rdv);
    }

    

    public void annuler(String id) throws EntiteIntrouvableException, ValidationException {
        RendezVous rdv = rechercher(id);
        if (rdv.getStatut() != StatutRDV.PLANIFIEE) {
            throw new ValidationException("Seul un rendez-vous planifie peut être annule.");
        }
        rdv.setStatut(StatutRDV.ANNULE);
        rdvDao.update(rdv);
    }

    public void demarrer(String id) throws EntiteIntrouvableException, ValidationException {
        RendezVous rdv = rechercher(id);
        if (rdv.getStatut() != StatutRDV.PLANIFIEE) {
            throw new ValidationException("Seul un rendez-vous planifie peut demarrer.");
        }
        rdv.setStatut(StatutRDV.EN_COURS);
        rdvDao.update(rdv);
    }

    public void terminer(String id) throws EntiteIntrouvableException, ValidationException, ConflitException {
        
        RendezVous rdv = rechercher(id);
        if (rdv.getStatut() != StatutRDV.EN_COURS) {
            throw new ValidationException("Seul un rendez-vous en cours peut être termine");
        }

        StatutRDV ancienStatut =rdv.getStatut();
        SalleRadiologie salle = salleDao.findById(rdv.getId_Salle());
        EquipementImagerie equip=null;
        double anciennesHeuresCumulees = 0;
        double anciennesHeuresRestantes = 0;
        StatutEquip ancienStatutEquipement=null;


        if (salle == null || salle.getIDEquipementAttribue() == null)
            throw new EntiteIntrouvableException();
        
        
        if (salle != null && salle.getIDEquipementAttribue() != null) {
            equip = equipementService.rechercher(salle.getIDEquipementAttribue());
            anciennesHeuresCumulees =equip.getHeurescumulees();
            anciennesHeuresRestantes =equip.getHeuresRestantesMaintenance();
            ancienStatutEquipement =equip.getStatut();

            
        }
        try {

            rdv.setStatut(StatutRDV.REALISE);
            rdvDao.update(rdv);
            if(equip != null){
                equipementService.decompterHeures(salle.getIDEquipementAttribue(),rdv.getDureeMinutes());
            }
            factureService.creerFacture(id);
        } catch (ValidationException| EntiteIntrouvableException| ConflitException e) {
            rdv.setStatut(ancienStatut);
            rdvDao.update(rdv);

            if(equip!=null){
                equipementService.restaurerEtat(equip.getID_Equipement(),
                    anciennesHeuresCumulees,
                    anciennesHeuresRestantes,
                    ancienStatutEquipement);
            }
            throw e;

        }
        
    }


    public List<RendezVous> getPlanningHebdo(LocalDate lundi) {
        LocalDate dimanche = lundi.plusDays(6);
        List<RendezVous> resultat = new ArrayList<>();
        for (RendezVous rdv : rdvDao.findAll()) {
            if (!rdv.getDate().isBefore(lundi) && !rdv.getDate().isAfter(dimanche)) {
                resultat.add(rdv);
            }
        }
        resultat.sort(Comparator.comparing(RendezVous::getDate).thenComparing(RendezVous::getHeureDebut));
        return resultat;
    }

    private void validerIds(RendezVous rdv) throws ValidationException, EntiteIntrouvableException {
        if (rdv == null) throw new ValidationException("Le rendez-vous est obligatoire.");
        if (rdv.getHeureDebut() == null) throw new ValidationException("L'heure du rendez-vous est obligatoire.");
        if(rdv.getID_Examen() == null || !examenDao.existsById(rdv.getID_Examen())) throw new EntiteIntrouvableException("examen introuvable");
        if (!patientDao.existsById(rdv.getId_Patient())) throw new EntiteIntrouvableException("Patient introuvable.");
        if (!medecinDao.existsById(rdv.getID_Medecin())) throw new EntiteIntrouvableException("Medecin introuvable.");
        if (!manipulateurDao.existsById(rdv.getID_manip())) throw new EntiteIntrouvableException("Manipulateur introuvable.");
        if (!salleDao.existsById(rdv.getId_Salle())) throw new EntiteIntrouvableException("Salle introuvable.");
        if (!examenDao.existsById(rdv.getID_Examen())) throw new EntiteIntrouvableException("Examen introuvable.");
        
    }
}
