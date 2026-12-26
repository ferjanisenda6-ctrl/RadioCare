package Controller;
import Entity.EquipementImagerie;
import Entity.Examen;
import Service.Examenservice;
import Service.ExceptionsServices.*;
import java.util.List;

public class ExamenController {
    private Examenservice examenservice;

    public ExamenController(Examenservice examenservice) {
        this.examenservice = examenservice;
    }
    
    //CRUD examen:
    public String ajouterExamen(Examen examen)throws ValidationException,ConflitException{
        try{
            examenservice.ajouter(examen);
            return "examen est ajouté avec succes";
        }catch(ValidationException e){
            return e.getMessage();
        }catch(ConflitException e){
            return e.getMessage();
        }

    }
    public String modifierExamen(String id,Examen examen){
        try{
            examenservice.modifier(id, examen);
            return "examen modifié avec succes!";
        }catch(ValidationException e){
            return e.getMessage();

        }catch(EntiteIntrouvableException e){
            return e.getMessage();
        }
    }
    public String supprimerExamen(String id){
        try{
            examenservice.supprimer(id);
            return "examen supprimé avec succes!";
        }catch(ValidationException e){
            return e.getMessage();
        }catch(EntiteIntrouvableException e){
            return e.getMessage();
        }
    }

    public Examen rechercherExamen(String id){
        try{
            return examenservice.rechercher(id);
        }catch(EntiteIntrouvableException e){
            return null;
        }
    }
    public List<Examen> listerExamens(){
        return examenservice.lister();
    } 

}
