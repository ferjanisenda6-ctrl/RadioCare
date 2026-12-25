package Service;

import java.util.List;

import DAO.ExamenDao;
import DAO.ManipulateurDao;
import DAO.MedecinDao;
import DAO.RdvDao;

import Entity.RendezVous;
import Entity.enums.StatutRDV;
import Entity.Constantes;
import Entity.Examen;
import Entity.ManipulateurRadio;
import Entity.MedecinRadiologue;
import java.time.YearMonth;


public class RemunerationService  {
    private final MedecinDao medecinDao;
    private final RdvDao rdvDao;
    private final ExamenDao examenDao;
    private final ManipulateurDao manipulationDao;

    public RemunerationService(MedecinDao medecinDao, RdvDao rdvDao, ExamenDao examenDao, ManipulateurDao manipulationDao) {
        this.medecinDao = medecinDao;
        this.rdvDao = rdvDao;
        this.examenDao = examenDao;
        this.manipulationDao = manipulationDao;
    }


    public double honorairesMedecin(String idMedecin) throws IllegalArgumentException {
        double honoraire = 0.0;//initialiser le montant total des honoraires
        List<RendezVous> rendezVousList = rdvDao.findAll();//la liste de tous les rendez-vous
        MedecinRadiologue medecin = medecinDao.findById(idMedecin);//recuprer le medecin par son id 
        //on verifie si le medecin existe ou pas
        if (medecin == null) {
            throw new IllegalArgumentException("Médecin introuvable avec l'ID : " + idMedecin);
        }

        //le parcours de la liste
        for (RendezVous rdv : rendezVousList) {
            if(rdv.getID_Medecin().equals(idMedecin)){
                if (rdv.getStatut() == StatutRDV.REALISE) {
                    for(Examen examen : examenDao.findAll()){
                        if(examen.getId().equals(rdv.getID_Examen())){
                            //pour calculer les honoraires du medecin on multiplie le tarif de l'examen par le pourcentage du medecin
                            honoraire += examen.getTarifHT()*medecin.getTarifPourcentageActe();
                        }
                    }
                }
            }
        }

        return honoraire; 
    }

    public double salaireManipulateur(String idManipulateur) throws IllegalArgumentException {
        double salaire = 0.0;//initialiser le montant total du salaire
        ManipulateurRadio manipulateur = manipulationDao.findById(idManipulateur);
        if (manipulateur == null) {
            throw new IllegalArgumentException("Manipulateur introuvable avec l'ID : " + idManipulateur );
        }
        List<RendezVous> rendezVousList = rdvDao.findAll();
        for (RendezVous rdv : rendezVousList) {
            if(rdv.getID_manip().equals(idManipulateur)){
                if(rdv.getStatut() == StatutRDV.REALISE){
                    for(Examen examen : examenDao.findAll()){
                        if(examen.getId().equals(rdv.getID_Examen())){
                            if (examen != null) {
                                //salaire=salaire pour tous les heures de travail + salaire pour les gardes du mois
                                salaire +=(examen.getDureeMinutes()/60)*manipulateur.getTarifHoraire()+manipulateur.getNbGardesMois()*Constantes.prix_garde;
                            }
                        }
                    }
                }
            }

        }
        return salaire;
    

    }

    public double honorairesMedecin(String idMedecin, YearMonth mois) throws IllegalArgumentException {
        MedecinRadiologue medecin = medecinDao.findById(idMedecin);
        if (medecin == null) throw new IllegalArgumentException("Médecin introuvable.");
        double total = 0;
        for (RendezVous rdv : rdvDao.findAll()) {
            if (rdv.getID_Medecin().equals(idMedecin)
                    && rdv.getStatut() == StatutRDV.REALISE
                    && rdv.getDate() != null
                    && YearMonth.from(rdv.getDate()).equals(mois)) {
                Examen examen = examenDao.findById(rdv.getID_Examen());
                if (examen != null) total += examen.getTarifHT() * medecin.getTarifPourcentageActe();
            }
        }
        return total;
    }

    public double salaireManipulateur(String idManipulateur, YearMonth mois) throws IllegalArgumentException {
        ManipulateurRadio manip = manipulationDao.findById(idManipulateur);
        if (manip == null) throw new IllegalArgumentException("Manipulateur introuvable.");
        double heures = 0;
        for (RendezVous rdv : rdvDao.findAll()) {
            if (rdv.getID_manip().equals(idManipulateur)
                    && rdv.getStatut() == StatutRDV.REALISE
                    && rdv.getDate() != null
                    && YearMonth.from(rdv.getDate()).equals(mois)) {
                heures += rdv.getDureeMinutes() / 60.0;
            }
        }
        return heures * manip.getTarifHoraire() + manip.getNbGardesMois() * Constantes.prix_garde;
    }

    public double totalHonorairesMois(YearMonth mois) {
        double total = 0;
        for (MedecinRadiologue medecin : medecinDao.findAll()) {
            total += honorairesMedecin(medecin.getID_Medecin(), mois);
        }
        return total;
    }

    public double totalSalairesMois(YearMonth mois) {
        double total = 0;
        for (ManipulateurRadio manip : manipulationDao.findAll()) {
            total += salaireManipulateur(manip.getID_manip(), mois);
        }
        return total;
    }
}
