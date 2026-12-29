package Controller;

import Entity.EquipementImagerie;
import Entity.JustificatifEquipement;
import Entity.SalleRadiologie;

import Service.EquipementService;
import Service.SalleService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.List;

import Service.ExceptionsServices.*;

public class MaterielController {
    private EquipementService equipementService;
    private SalleService salleService;
    
    
    public MaterielController(EquipementService equipementService, SalleService salleService) {
        this.equipementService = equipementService;
        this.salleService = salleService;
    }
    //CRUD de l'equipement:
    public String ajouterEquipement(EquipementImagerie E){
        try{
            equipementService.ajouter(E);
            return "l'equipement est ajoute avec succes";
        }catch(Exception e){
            return e.getMessage();
        }

    }
    public String modifierEquipement(String id,EquipementImagerie equipement){
        try{
            equipementService.modifier(id, equipement);
            return "equipement modifié avec succes!";
        }catch(Exception e){
            return e.getMessage();
        }
    }
    public String supprimerEquipement(String id){
        try{
            equipementService.supprimer(id);
            return "equipement supprimé avec succes!";
        }catch(Exception e){
            return e.getMessage();
        }
    }

    public EquipementImagerie rechercherEquipement(String id){
        try{
            return equipementService.rechercher(id);
        }catch(Exception e){
            return null;
        }
    }
    public List<EquipementImagerie> listerEquipements(){
        return equipementService.lister();
    }
    public String decompterHeures(String id,int minutes){
        try{
            equipementService.decompterHeures(id, minutes);
            return "Heures decompté avec succes!";
        }catch(Exception e){
            return e.getMessage();
        }
    
    }
    public List<EquipementImagerie>getAlertesMaintenance(){
        return equipementService.getAlertesMaintenance();
        
    }
    public List<String> getRapportUsure(){
        return equipementService.getRapportUsure();

    }
    public String effectuerMaintenance(String id,double quota){
        try{
            equipementService.effectuerMaintenance(id, quota);
            return "maintenance effectuee";
        }catch(Exception e){
            return e.getMessage();
        }

    }
    public String declarerPanne(String id){
        try{
            equipementService.declarerPanne(id);
            return "Panne declaré!";
        }catch(Exception e){
            return e.getMessage();
        }
    }
    public String ajouterJustificatif(JustificatifEquipement j){
        try{
            equipementService.ajouterJustificatif(j);
            return "justificatif ajouté avec succes!";
        }catch(ValidationException e){
            return e.getMessage();
        }catch(EntiteIntrouvableException e){
            return e.getMessage();
        }
    }

    public List<JustificatifEquipement> listerJustificatifsEquipement(String idE){
        return equipementService.listerJustificatifsEquipement(idE);

    }

    public double totalFacturePiecesRechargeMois(YearMonth mois){
        try{
            return equipementService.totalFacturePiecesRechargeMois(mois);
        }catch(Exception e){
            return 0.0;
        }
    }
    //crud Salle
    public String ajouterSalle(SalleRadiologie salle){
        try{
            salleService.ajouter(salle);
            return "la salle est ajouté avec succes";
        }catch(ValidationException e){
            return e.getMessage();
        }catch(ConflitException e){
            return e.getMessage();
        }catch(EntiteIntrouvableException e){
            return e.getMessage();
        }
    }
    public String modifierSalle(String id,SalleRadiologie salle){
        try{
            salleService.modifier(id, salle);
            return "salle modifié avec succes!";
        }catch(ValidationException e){
            return e.getMessage();

        }catch(EntiteIntrouvableException e){
            return e.getMessage();
        }
    }
    public String supprimerSalle(String id){
        try{
            salleService.supprimer(id);
            return "salle supprimé avec succes!";
        }catch(ValidationException e){
            return e.getMessage();
        }catch(EntiteIntrouvableException e){
            return e.getMessage();
        }
    }

     public SalleRadiologie rechercherSalle(String id){
        try{
            return salleService.rechercher(id);
        }catch(EntiteIntrouvableException e){
            return null;
        }
    }
    public List<SalleRadiologie> listerSalles(){
        return salleService.lister();
    }
    public boolean verifierDisponibiliteSalle(String id, LocalDate date, LocalTime debut, int dureeMinutes) {
        try {
            return salleService.estDisponible(id, date, debut, dureeMinutes);
        } catch (EntiteIntrouvableException e) {
            return false;
        }
   }

    public boolean verifierConformiteSalle(SalleRadiologie salle) {
        return salleService.estConforme(salle);
    }



}
