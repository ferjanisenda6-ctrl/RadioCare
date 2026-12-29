package Service;

import Entity.Constantes;
import Entity.EquipementImagerie;
import Entity.JustificatifEquipement;
import Entity.RendezVous;
import Entity.SalleRadiologie;
import Entity.enums.StatutEquip;
import Entity.enums.StatutRDV;
import Entity.enums.TypeJustificatif;
import DAO.EquipementDao;
import DAO.JustificatifEquipementDao;
import DAO.RdvDao;
import DAO.SalleDao;

import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import util.*;


public class EquipementService {
    private final EquipementDao equipementDao;
    private final RdvDao rdvDao;
    private final SalleDao salleDao;
    private final JustificatifEquipementDao justificatifEquipementDao;
    public EquipementService(EquipementDao equipementDao, RdvDao rdvDao, SalleDao salleDao,JustificatifEquipementDao justificatifEquipementDao) {
        this.equipementDao = equipementDao;
        this.rdvDao = rdvDao;
        this.salleDao = salleDao;
        this.justificatifEquipementDao=justificatifEquipementDao;
    }

    private void validerEquipement(EquipementImagerie E) throws ValidationException{
        if (E.getHeurescumulees()<0 || E.getHeuresRestantesMaintenance()<0){
            throw new ValidationException("les heures cumulees et restantes doit etre positives ou egale a 0!");
        }
        if(E.getStatut()==null){
            throw new ValidationException("l'equipement doit avoir un statut!");
        }
    
    }


    public void ajouter(EquipementImagerie E) throws ValidationException {
        //generation de l'id 
        String id = IdGenerator.genererIdString(
            "ED",
            equipementDao.findAll(),
            EquipementImagerie::getID_Equipement
        );
        E.setID_Iquipement(id);

        
        validerEquipement(E);
        if(equipementDao.findById(E.getID_Equipement())!=null){
            throw new ValidationException("l'equipement E ayant l'id "+E.getID_Equipement()+" deja existe!");

        }
        equipementDao.save(E);
    }

    public void modifier(String id, EquipementImagerie E) throws EntiteIntrouvableException,ValidationException,ConflitException{
        validerEquipement(E);
        if(rechercher(id)==null){
            throw new EntiteIntrouvableException("l'equipement ayant l'id "+id+" n'existe pas!");

        }
        equipementDao.update(E);
    }

    public void supprimer(String id) throws ValidationException, EntiteIntrouvableException {
        List<SalleRadiologie> salleRadiologies=salleDao.findAll();
        for(SalleRadiologie s:salleRadiologies){
            if(s.getIDEquipementAttribue()==id){
                throw new ValidationException("Impossible de supprimer l'equipement car il est attribue à une salle!");
            }
        }
        if(!equipementDao.existsById(id)){
            throw new EntiteIntrouvableException("l'equipement n'existe pas!");

        }
        equipementDao.delete(id);

    }

    public EquipementImagerie rechercher(String id) throws EntiteIntrouvableException, ValidationException {
        EquipementImagerie E=equipementDao.findById(id);
        
        return E;

    }


    public List<EquipementImagerie> lister() {
        return equipementDao.findAll();
      
    }

    public void decompterHeures(String id,int minutes) throws EntiteIntrouvableException,ValidationException{
        if(minutes<=0){
            throw new ValidationException("la duree de fonctionnement doit etre strictement positive!");

        }
        EquipementImagerie equipement=equipementDao.findById(id);
        if(equipement==null){
            throw new EntiteIntrouvableException("l'equipement n'existe pas!");
        }
        double heures=minutes/60.0;
        equipement.setHeurescumulees(equipement.getHeurescumulees()+heures);
        double restantes =equipement.getHeuresRestantesMaintenance()-heures;
        if(restantes<=0){
            equipement.setHeuresRestantesMaintenance(0);
            equipement.setStatut(StatutEquip.EN_MAINTENANCE);
        }else{
            equipement.setHeuresRestantesMaintenance(restantes);
        }
        equipementDao.update(equipement);


    }

    public void restaurerEtat(String id,double heuresCumulees,double heuresRestantes,Entity.enums.StatutEquip statut) throws EntiteIntrouvableException {

        EquipementImagerie equipement =equipementDao.findById(id);

        if (equipement == null) {
            throw new EntiteIntrouvableException(
                    "L'equipement est introuvable.");
        }

        equipement.setHeurescumulees(heuresCumulees);
        equipement.setHeuresRestantesMaintenance(heuresRestantes);
        equipement.setStatut(statut);
        equipementDao.update(equipement);
    }

    public List<EquipementImagerie> getAlertesMaintenance(){
        List<EquipementImagerie> equipementImageries=equipementDao.findAll();
        List<EquipementImagerie> alertes=new ArrayList<>();
        for(EquipementImagerie e: equipementImageries){
            if(e.getHeuresRestantesMaintenance()<=Constantes.seuil_alerte_heures){
                alertes.add(e);
            }
        }
        return alertes;
    }

    public List<String> getRapportUsure(){
        List<String> rapport=new ArrayList<>();
        for(EquipementImagerie e :equipementDao.findAll()){
            double totalecycles=e.getHeurescumulees()+e.getHeuresRestantesMaintenance();
            double pourcentageUsure=(totalecycles>0) ?(e.getHeurescumulees()/totalecycles)*100:0.0;
            String ligne="ID: "+e.getID_Equipement()
               +" | Type: "+e.getType()
               +" | Cumulees: "+e.getHeurescumulees()
               +" | Restantes: "+e.getHeuresRestantesMaintenance()
               +" |Usure: "+pourcentageUsure+" %"
               +" |Statut: "+e.getStatut();

            rapport.add(ligne);
        }
        return rapport;

    }
    public void effectuerMaintenance(String id,double quota)throws EntiteIntrouvableException,ValidationException{
        //le quota c'est le nombre de fonctionnement autorise avant la prochaine maintenance prevue
        if(quota<=0){
            throw new ValidationException("le quota doit etre strictement positif!");
        }
        if(id==null || !equipementDao.existsById(id)){
            throw new EntiteIntrouvableException("l'equipement d'ID "+id+" est introuvable!");

        }
        EquipementImagerie e=equipementDao.findById(id);
        e.setHeuresRestantesMaintenance(quota);
        e.setStatut(StatutEquip.EN_SERVICE);
        equipementDao.update(e);
    }
    
   //on declare la liste des rdvs qui sont futur planifiee sur un equipement qui est en panne    
    public List<RendezVous> declarerPanne(String id) throws EntiteIntrouvableException{
        EquipementImagerie e=equipementDao.findById(id);
        if(e==null){
            throw new EntiteIntrouvableException("l'equipement d'ID "+id+" est introuvable!");
        }
        //passer l'equipement en panne
        e.setStatut(StatutEquip.EN_PANNE);
        equipementDao.update(e);
        //chercher les rendez-vous futur planifies sur cet equipement (via sa salle)
        List<RendezVous> rendezVousImpactes=new ArrayList<>();
        for(RendezVous rdv:rdvDao.findAll()){
            SalleRadiologie s=salleDao.findById(rdv.getId_Salle());
            boolean memeEquipement=(s!=null)&&(id.equals(s.getIDEquipementAttribue()));
            boolean equipFuturEtPlanifiee=(rdv.getStatut()==StatutRDV.PLANIFIEE)&&(rdv.getDate().isAfter(LocalDate.now()));
            if(memeEquipement && equipFuturEtPlanifiee){
                rendezVousImpactes.add(rdv);
            }
            
        }
        return rendezVousImpactes;


    }

    public void ajouterJustificatif(JustificatifEquipement j) throws EntiteIntrouvableException,ValidationException{
        if(equipementDao.findById(j.getID_Equipement())==null)
            throw new EntiteIntrouvableException("l'equipement introuvable");
        if(j.getReference()==null || j.getReference().length()==0 ||  !(j.getReference().substring(0, 3).equals("PJ-") || j.getReference().substring(0, 7).equals("FAC-PR")) )
            throw new ValidationException("la reference doit commancer PJ-(piece justificatif) ou FAC-PR(facture piece rechange)");
        if(j.getDescription()==null || j.getDescription().length()==0)
            throw new  ValidationException("la description est non vide");
        if(j.getMontant()<0)
            throw new  ValidationException("le mantant doit etre positif");

        if(j.getId()==null){
            if (j.getTypeJustificatif()==TypeJustificatif.PIECE_JUSTIFICATIF){
            String id = IdGenerator.genererIdString(
                j.getReference().substring(0, 3),
                justificatifEquipementDao.findAll(), 
                JustificatifEquipement::getId);
            j.setId(id);
            }
            if (j.getTypeJustificatif()==TypeJustificatif.FACTURE_PIECE_RECHANGFE){
            String id = IdGenerator.genererIdString(
                j.getReference().substring(0, 7),
                justificatifEquipementDao.findAll(), 
                JustificatifEquipement::getId);
            j.setId(id);
            }
        }
        if (j.getDateSaisie() == null) {
            j.setDateSaisie(LocalDate.now());
        }
        justificatifEquipementDao.save(j);

    }


    public List<JustificatifEquipement> listerJustificatifsEquipement(String idEquipement){

        return justificatifEquipementDao.findByEquipement(idEquipement);
    }

    public double totalFacturePiecesRechargeMois(YearMonth mois) {
        if (mois == null) {
            throw new IllegalArgumentException("Le mois est obligatoire.");
        }

        double total = 0.0;
        for (JustificatifEquipement justificatif : justificatifEquipementDao.findAll()) {
            if (justificatif.getTypeJustificatif()== TypeJustificatif.FACTURE_PIECE_RECHANGFE 
                    && justificatif.getDateSaisie() != null
                    && YearMonth.from(justificatif.getDateSaisie()).equals(mois)) {
                total += justificatif.getMontant();
            }
        }
        
        return total;

    }

}