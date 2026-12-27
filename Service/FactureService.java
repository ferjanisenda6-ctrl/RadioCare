package Service;

import Entity.FactureMedicale;
import DAO.FactureDao;
import DAO.RdvDao;
import Entity.RendezVous;
import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;

import java.util.List;
import java.util.ArrayList;

import DAO.ExamenDao;
import Entity.Examen;
import DAO.PaiementDao;
import DAO.PatientDao;
import Entity.Patient;
import Entity.enums.StatutPaiement;
import Entity.Constantes;
import java.time.LocalDate;
import util.*;

public class FactureService implements CRUDService<FactureMedicale>{
    private final FactureDao factureDao ;
    private final RdvDao rdvDao ;
    private final ExamenDao examenDao ;
    private final PatientDao patientDao ;
    private final PaiementDao paiementDao;

    

    public FactureService(FactureDao factureDao, RdvDao rdvDao, ExamenDao examenDao, PatientDao patientDao) {
        this(factureDao, rdvDao, examenDao, patientDao, new PaiementDao());
    }

    public FactureService(FactureDao factureDao, RdvDao rdvDao, ExamenDao examenDao,
            PatientDao patientDao, PaiementDao paiementDao) {
        this.factureDao = factureDao;
        this.rdvDao = rdvDao;
        this.examenDao = examenDao;
        this.patientDao = patientDao;
        this.paiementDao = paiementDao;
    }

    public FactureMedicale creerFacture(String idRdv) throws ValidationException, EntiteIntrouvableException, ConflitException {
        //trouver le rendez-vous correspondant à l'ID fourni
        RendezVous rdv = rdvDao.findById(idRdv);
        if (rdv == null) {
            throw new EntiteIntrouvableException("Le rendez-vous avec l'ID " + idRdv + " est introuvable.");
        }  
        if(rdv.getStatut() != Entity.enums.StatutRDV.REALISE){
            throw new ConflitException("Une facture ne peut être creee que pour un rendez-vous realise.");
        }
        for (FactureMedicale facture : factureDao.findAll()) {
            if (facture.getID_RDV().equals(idRdv)) {
                throw new ConflitException("Une facture existe dejà pour le rendez-vous avec l'ID " + idRdv + ".");
            }
        }
        Examen examen = examenDao.findById(rdv.getID_Examen());
        
        if (examen == null) {
            throw new EntiteIntrouvableException("L'examen avec l'ID " + rdv.getID_Examen() + " est introuvable.");
        }
        Patient patient = patientDao.findById(rdv.getId_Patient());
        if (patient == null) {
            throw new EntiteIntrouvableException("Le patient avec l'ID " + rdv.getId_Patient() + " est introuvable.");
        }
        double montantHT = examen.getTarifHT();
        double montantTTC = montantHT * (1 + Constantes.taux_tva); // Ajout de la TVA de 19%

        double partAssurance = 0;
        if(patient.getNumAssurance()!=0 ){
            partAssurance = montantTTC * Constantes.part_assurance; // 70% du montant TTC
        }
        double partPatient = montantTTC - partAssurance;
        FactureMedicale facture = new FactureMedicale();
        
        int numeroFacture = IdGenerator.genererIdInt(
            factureDao.findAll(), 
            FactureMedicale::getNumFacture);
        facture.setNumFacture(numeroFacture);

        while (factureDao.findById(String.valueOf(numeroFacture)) != null) {
            numeroFacture++;
        }
        facture.setNumFacture(numeroFacture);
        facture.setID_RDV(idRdv);
        facture.setID_Patient(rdv.getId_Patient());
        facture.setMontantHT(montantHT);
        facture.setMontantTTC(montantTTC);
        facture.setPartAssurance(partAssurance);
        facture.setPartPatient(partPatient);
        facture.setStatutPaiement(StatutPaiement.EN_ATTENTE);
        factureDao.save(facture);//sauvegarder 

        patient.setSoldeCompte(patient.getSoldeCompte()+partPatient);

        patientDao.update(patient);
        return facture;
    }

    public FactureMedicale genererDepuisRdv(RendezVous rdv)
            throws ValidationException, EntiteIntrouvableException, ConflitException {
        if (rdv == null) {
            throw new ValidationException("Le rendez-vous est obligatoire.");
        }
        return creerFacture(rdv.getID_RDV());
    }

    @Override
    public void ajouter(FactureMedicale facture) throws ValidationException, ConflitException, EntiteIntrouvableException {
        validerFacture(facture);
        if (factureDao.findById(String.valueOf(facture.getNumFacture())) != null) {
            throw new ConflitException("Une facture existe dejà avec ce numero.");
        }
        if (factureDao.findByIdRdv(facture.getID_RDV()) != null) {
            throw new ConflitException("Une facture existe dejà pour ce rendez-vous.");
        }
        factureDao.save(facture);
    }

    @Override
    public FactureMedicale rechercher(String id) throws EntiteIntrouvableException, ValidationException {
        FactureMedicale facture = factureDao.findById(id);
        if (facture == null) {
            throw new EntiteIntrouvableException("La facture avec l'ID " + id + " est introuvable.");
        }
        return facture;
    }

    public List<FactureMedicale> lister() {
        return factureDao.findAll();
    }
    @Override
    public void modifier(String id, FactureMedicale factureMedicale) throws EntiteIntrouvableException, ValidationException {
        FactureMedicale facture = rechercher(id);
        factureMedicale.setNumFacture(facture.getNumFacture());
        validerFacture(factureMedicale);

        for (Entity.Paiement paiement : paiementDao.findAll()) {
            if (paiement.getNumFacture() == facture.getNumFacture()) {
                throw new ValidationException("Impossible de modifier une facture dejà payee.");
            }
        }

        factureDao.update(factureMedicale);
    }
    @Override
    public void supprimer(String id) throws ValidationException, EntiteIntrouvableException {
        FactureMedicale facture = rechercher(id);
        validerFacture(facture);
        for (Entity.Paiement paiement : paiementDao.findAll()) {
            if (paiement.getNumFacture() == facture.getNumFacture()) {
                throw new ValidationException("Impossible de supprimer une facture dejà payee.");
            }
        }
        Patient patient = patientDao.findById(facture.getID_Patient());
        if (patient != null) {
            double nouveauSolde = patient.getSoldeCompte() - facture.getPartPatient();
            if (nouveauSolde < 0) {
                nouveauSolde = 0;
            }
            patient.setSoldeCompte(nouveauSolde);
            patientDao.update(patient);
        }
        boolean supprime = factureDao.delete(id);
        if (!supprime) {
            throw new EntiteIntrouvableException("La facture avec l'ID " + id + " est introuvable.");
        }
    }


    public List<FactureMedicale> getFacturesPatient(String cin) throws EntiteIntrouvableException, ValidationException {
        Patient patient = patientDao.findById(cin);
        if (patient == null) {
            throw new EntiteIntrouvableException("Le patient avec le CIN " + cin + " est introuvable.");
        }
        List<FactureMedicale> factures = factureDao.findByIdPatient(cin);
        return factures;
    }

    public List<FactureMedicale> getFacturesParStatut(StatutPaiement statut)
            throws ValidationException {
        if (statut == null) {
            throw new ValidationException("Le statut de paiement est obligatoire.");
        }
        List<FactureMedicale> resultat = new ArrayList<>();
        for (FactureMedicale facture : factureDao.findAll()) {
            if (facture.getStatutPaiement() == statut) {
                resultat.add(facture);
            }
        }
        return resultat;
    }

    public void marquerEnRetard(int nombreJours) throws ValidationException {
        if (nombreJours <= 0) {
            throw new ValidationException("Le nombre de jours doit être superieur à zero.");
        }

        for (FactureMedicale facture : factureDao.findAll()) {
            if (facture.getStatutPaiement() == StatutPaiement.REGLEE) {
                continue;
            }
            RendezVous rdv = rdvDao.findById(facture.getID_RDV());
            if (rdv != null && rdv.getDate() != null
                    && rdv.getDate().plusDays(nombreJours).isBefore(LocalDate.now())) {
                facture.setStatutPaiement(StatutPaiement.RETARD);
                factureDao.update(facture);
            }
        }
    }

    public double getBilanPatient(String cin) throws EntiteIntrouvableException {
        Patient patient = patientDao.findById(cin);
        if (patient == null) {
            throw new EntiteIntrouvableException("Le patient avec le CIN " + cin + " est introuvable.");
        }

        double resteAPayer = 0;
        for (FactureMedicale facture : factureDao.findByIdPatient(cin)) {
            double dejaPaye = 0;
            for (Entity.Paiement paiement : paiementDao.findAll()) {
                if (paiement.getNumFacture() == facture.getNumFacture()) {
                    dejaPaye += paiement.getMontantRecu();
                }
            }
            resteAPayer += facture.getPartPatient() - dejaPaye;
        }
        return resteAPayer;
    }


   

    


    public void validerFacture(FactureMedicale facture) throws ValidationException, EntiteIntrouvableException {
        if (facture == null) {
            throw new EntiteIntrouvableException("La facture ne peut pas être nulle.");
        }
        if(facture.getID_Patient()==null || facture.getID_RDV()==null){
            throw new ValidationException("L'ID du patient et l'ID du rendez-vous ne peuvent pas être nuls.");
        }
        if (patientDao.findById(facture.getID_Patient()) == null) {
            throw new EntiteIntrouvableException("Le patient de la facture est introuvable.");
        }
        if (rdvDao.findById(facture.getID_RDV()) == null) {
            throw new EntiteIntrouvableException("Le rendez-vous de la facture est introuvable.");
        }
        if (facture.getNumFacture() <= 0) {
            throw new ValidationException("Le numero de facture doit être superieur à zero.");
        }
        if (facture.getMontantHT() <= 0) {
            throw new ValidationException("Le montant H.T. doit être superieur à zero.");
        }
        double montantTTC = facture.getMontantHT() * (1 + Constantes.taux_tva);
        double ecartTTC = Math.abs(facture.getMontantTTC() - montantTTC);
        double ecartParts = Math.abs((facture.getPartAssurance() + facture.getPartPatient()) - facture.getMontantTTC());
        if (ecartTTC > 0.01 || ecartParts > 0.01) {
            throw new ValidationException("Le montant TTC ou la repartition assurance/patient est incorrect.");
        }
    }
    
    
}

