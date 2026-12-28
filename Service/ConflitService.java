package Service;
import Entity.RendezVous;
import Entity.Constantes;
import Entity.EquipementImagerie;
import Entity.SalleRadiologie;
import Entity.enums.Habilitations;
import Entity.enums.StatutEquip;
import Entity.enums.StatutRDV;
import Entity.enums.Type;
import Entity.ManipulateurRadio;
import Entity.Patient;


import DAO.RdvDao;
import DAO.EquipementDao;
import DAO.SalleDao;
import DAO.ManipulateurDao;
import DAO.PatientDao;


import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import java.time.*;




public class ConflitService {
    private final RdvDao rdvDao;
    private final EquipementDao equipementDao;
    private final SalleDao salleDao;
    private final ManipulateurDao manipDao;
    private final PatientDao patientDao;
    public ConflitService(RdvDao rdvDao, EquipementDao equipementDao, SalleDao salleDao, ManipulateurDao manipDao,
            PatientDao patientDao) {
        this.rdvDao = rdvDao;
        this.equipementDao = equipementDao;
        this.salleDao = salleDao;
        this.manipDao = manipDao;
        this.patientDao = patientDao;
      
    }
    
    //conflit 1: Double reservation de  Equipement /Salle:
    public void verifierSalleEtEquipement (RendezVous rendezVous)throws ConflitException,EntiteIntrouvableException{
        SalleRadiologie salle=salleDao.findById(rendezVous.getId_Salle());
        LocalTime debut=rendezVous.getHeureDebut();
        LocalTime fin=debut.plusMinutes(rendezVous.getDureeMinutes());
        if(salle==null || !salleDao.existsById(salle.getId_Salle())){
            throw new EntiteIntrouvableException("la salle est introuvable");

        }
        String idEquipement=salle.getIDEquipementAttribue();
        if(idEquipement==null){
            throw new EntiteIntrouvableException("l'equipement est introuvable!");
        }
        EquipementImagerie equipementImagerie=equipementDao.findById(salle.getIDEquipementAttribue());
        if(equipementImagerie==null){
            throw new EntiteIntrouvableException("l'equipement est introuvable!");
        }
        for(RendezVous rdv : rdvDao.findAll()){
            LocalTime finRdv=rdv.getHeureDebut().plusMinutes(rdv.getDureeMinutes());
            boolean chevauchement =debut.isBefore(finRdv) && fin.isAfter(rdv.getHeureDebut());
            if(rdv.getStatut()!=StatutRDV.ANNULE && rdv.getDate().equals(rendezVous.getDate()) && chevauchement){
                if(rendezVous.getId_Salle().equals(rdv.getId_Salle())){
                    throw new ConflitException("la salle est deja reservé de "+rdv.getHeureDebut()+" à"+ finRdv);
                }
                
            SalleRadiologie autreSalle = salleDao.findById(rdv.getId_Salle());
            if (autreSalle != null && idEquipement.equals(autreSalle.getIDEquipementAttribue())) {
                throw new ConflitException(
                        "L'equipement " + idEquipement + " est deja reserve dans la salle "
                        + rdv.getId_Salle() + " de " + rdv.getHeureDebut() + " a " + finRdv);
            }
            }

        }
       

    }
    //Conflit 2: Chevauchement d'Agenda du Medecin/Manip:
    public void verifierAgenda(RendezVous rendezVous) throws ConflitException{
        LocalTime finRendezVous=rendezVous.getHeureDebut().plusMinutes(rendezVous.getDureeMinutes());
        for(RendezVous rdv:rdvDao.findAll()){
            //Si on veut modifier le mm rendez-vous
            if (rendezVous.getID_RDV() != null && rendezVous.getID_RDV().equals(rdv.getID_RDV())) {
                  continue;
            }
            LocalTime finRdv=rdv.getHeureDebut().plusMinutes(rdv.getDureeMinutes());
            boolean chevauchement=rendezVous.getHeureDebut().isBefore(finRdv) && finRendezVous.isAfter(rdv.getHeureDebut());
            if(rdv.getStatut()!=StatutRDV.ANNULE && rdv.getDate().equals(rendezVous.getDate()) && chevauchement ){
                if(rdv.getID_Medecin().equals(rendezVous.getID_Medecin())){
                    throw new ConflitException("Medecin est deja affecte de "+rdv.getHeureDebut()+" à "+finRdv);

                }
                if(rdv.getID_manip().equals(rendezVous.getID_manip())){
                    throw new ConflitException("Manipulateur Radio dejà affecte de "+rdv.getHeureDebut()+" à "+finRdv);
                }
                
            }
        }
    }
    
    //Conflit 3: Depassemnt du potentiel d'heures materiel:
    public void verifierQuotaHeures(RendezVous rdv) throws ConflitException,EntiteIntrouvableException{
        SalleRadiologie salle=salleDao.findById(rdv.getId_Salle());
        if(salle==null || salle.getId_Salle()==null){
            throw new EntiteIntrouvableException("la salle est introuvable!");
        }
        EquipementImagerie equipement =equipementDao.findById(salle.getIDEquipementAttribue());
        if(equipement==null){
            throw new EntiteIntrouvableException("l'equipement est introuvable!");
        }
        if(equipement.getStatut()!=StatutEquip.EN_SERVICE){
            throw new ConflitException("l'equipement n'est pas en service!");
        }
        if((rdv.getDureeMinutes()/60.0)>equipement.getHeuresRestantesMaintenance()){
            throw new  ConflitException("Quota d'heures depasse les heures restantes avant maintenance!");
        }
  
    }

    //Conflit 4:Incompatibilite d'Habilitation Personnel:
    public void verifierHabilitation(RendezVous rdv) throws ConflitException,EntiteIntrouvableException{
        SalleRadiologie salle=salleDao.findById(rdv.getId_Salle());
        if(salle==null || salle.getId_Salle()==null){
            throw new EntiteIntrouvableException("la salle est introuvable!");
        }
        EquipementImagerie E=equipementDao.findById(salle.getIDEquipementAttribue());
        if(E==null){
            throw new EntiteIntrouvableException("l'equipement est introuvable!");
        }
        ManipulateurRadio manip=manipDao.findById(rdv.getID_manip());
        if(manip==null){
            throw new EntiteIntrouvableException("le manipulateur radio est introuvable!");
        }
        if((E.getType()==Type.IRM && !manip.getHabilitations().contains(Habilitations.IRM)) || 
        (E.getType()==Type.SCANNER_CT && !manip.getHabilitations().contains(Habilitations.SCANNER))
        || (E.getType()==Type.TABLE_RX && !manip.getHabilitations().contains(Habilitations.RAYONS_X))){
            throw new ConflitException("Incompatibilite d'habilitaion du manipulateur radio!");
            
        }

    }

    //Conflit 5:Bloquage Medical / Financier Patient :
    public void verifierPatient(RendezVous rdv) throws ConflitException,EntiteIntrouvableException{
        Patient patient=patientDao.findById(rdv.getId_Patient());
        if(patient==null){
            throw new EntiteIntrouvableException("le patient est introuvable!");
        }
        if(patient.getContreIndication()!=null && !patient.getContreIndication().isBlank()){
            throw new ConflitException("le patient est bloque : il possede une contre indication "+patient.getContreIndication());
        }
        if( patient.getSoldeCompte()>Constantes.seuil_debit_max){
            throw new ConflitException("le patient est bloque car son solde a depasse le seuil de debit maximal!");
        }
    }

    //une methode d'entree qui verifie un rdv (appelle les 5 controles)
    public void verifier(RendezVous rdv) throws ConflitException,EntiteIntrouvableException{
        verifierSalleEtEquipement(rdv);
        verifierAgenda(rdv);
        verifierQuotaHeures(rdv);
        verifierHabilitation(rdv);
        verifierPatient(rdv);
    }


}