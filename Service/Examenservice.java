package Service;

import Entity.RendezVous;
import Entity.enums.StatutRDV;
import Entity.Examen;

import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;

import java.util.List;

import DAO.ExamenDao;
import DAO.RdvDao;

public class Examenservice implements CRUDService<Examen> {
    private ExamenDao examenDao = new ExamenDao();
    private RdvDao rdvDao = new RdvDao();

    @Override
    public void ajouter(Examen examen) throws ValidationException, ConflitException {
        if(examen==null || examen.getID_Examen()==null || examen.getID_Examen().isEmpty()){
            throw new ValidationException("l'ID de l'examen est obligatoire et ne doit pas etre vide");
        }
        if(examenDao.findById(examen.getID_Examen())!=null){
            throw new ConflitException("l'ID de l'examen existe deja donc impossible d'ajouter un nouveau rendez-vous pour cet examen");
        }
        examenDao.save(examen);
    }
    
    @Override
    public void modifier(String id, Examen examen) throws EntiteIntrouvableException, ValidationException {
        if(examen ==null|| examen.getID_Examen()==null || examen.getID_Examen().isEmpty()){
            throw new ValidationException("l'ID de l'examen est obligatoire et ne doit pas etre vide");
        }
        if(rechercher(id)==null){
            throw new EntiteIntrouvableException("l'examen avec l'ID "+id+" est introuvable");
        }
        examenDao.update(examen);
    }

    @Override
    public void supprimer(String id) throws ValidationException, EntiteIntrouvableException {
        if(id==null){
            throw new ValidationException("l'ID de l'examen est obligatoire et ne doit pas etre vide");
        }
        boolean supprime=examenDao.delete(id);
        if(!supprime){
            throw new EntiteIntrouvableException("l'examen avec l'ID "+id+" est introuvable");
        }
        
    }

    @Override
    public Examen rechercher(String id) throws EntiteIntrouvableException {
        Examen examen=examenDao.findById(id);
        if(examen==null){
            throw new EntiteIntrouvableException("l'examen avec l'ID "+id+" est introuvable");
        }
        return examen;
    }

    @Override
    public List<Examen> lister() {
        return examenDao.findAll();
    }

    public void tarifExamen(String idExamen, double nouveauTarif) throws EntiteIntrouvableException, ValidationException {
        Examen examen = rechercher(idExamen);
        if (examen == null) {
            throw new EntiteIntrouvableException("L'examen avec l'ID " + idExamen + " est introuvable.");
        }
        if (nouveauTarif < 0) {
            throw new ValidationException("Le tarif ne peut pas être négatif.");
        }else{
            examen.setTarifHT(nouveauTarif);
            examenDao.update(examen);
        }
    }

    public void dureeExamen(String idExamen, int nouvelleDuree) throws EntiteIntrouvableException, ValidationException {
        Examen examen = rechercher(idExamen);
        if (examen == null) {
            throw new EntiteIntrouvableException("L'examen avec l'ID " + idExamen + " est introuvable.");
        }
        if (nouvelleDuree <= 0) {
            throw new ValidationException("La durée doit être supérieure à zéro.");
        }else{
            examen.setDureeMinutes(nouvelleDuree);
            examenDao.update(examen);
        }
    }
}

    
