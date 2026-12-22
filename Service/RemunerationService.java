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
}
