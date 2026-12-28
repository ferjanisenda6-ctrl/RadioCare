package Service;

import DAO.ManipulateurDao;
import DAO.RdvDao;
import Entity.ManipulateurRadio;
import Entity.RendezVous;
import Entity.enums.StatutRDV;
import Service.ExceptionsServices.*;
import Service.ExceptionsServices.EntiteIntrouvableException;
import util.IdGenerator;

import java.util.List;


public class ManipService implements CRUDService<ManipulateurRadio> {
    private final ManipulateurDao manipulateurDao;
    private final RdvDao rdvDao;
    //constructeur on va l'injecter dans le maincontroller
    public ManipService(ManipulateurDao manipulateurDao, RdvDao rdvDao) {
        this.manipulateurDao = manipulateurDao;
        this.rdvDao = rdvDao;
    }
    //crud
    @Override
    public void ajouter(ManipulateurRadio manipulateurRadio) throws ValidationException, ConflitException {
        
        String id = IdGenerator.genererIdString(
            "MAN",
            manipulateurDao.findAll(), 
            ManipulateurRadio::getID_manip);
        manipulateurRadio.setID_manip(id);

        validerManipRadio(manipulateurRadio);
        if(manipulateurDao.existsById(manipulateurRadio.getID_manip())){
            throw new ConflitException("le manipulateurRadio exsiste deja! ");
        }
        manipulateurDao.save(manipulateurRadio);
        
    }

    @Override
    public void modifier(String id, ManipulateurRadio manipRadio) throws EntiteIntrouvableException, ValidationException {
        validerManipRadio(manipRadio);//on verifie la validation du manip en parametre
        if(!manipulateurDao.existsById(id)){
            throw new EntiteIntrouvableException("le manipulateur radio n'existe pas");
        }
        manipRadio.setID_manip(id);
        manipulateurDao.update(manipRadio);  
    }

    @Override
    public void supprimer(String id) throws ValidationException, EntiteIntrouvableException {
        List<RendezVous> rendezVous=rdvDao.findAll();//on doit verifier que le manipulateur radio n'admet pas du rdv planifie
        boolean RDVactif=false;
        for(RendezVous R: rendezVous){
            if(R.getID_manip().equals(id) && R.getStatut()!=StatutRDV.ANNULE){
                RDVactif=true;
                break;
            }

        }
        if(RDVactif==true){
            throw new ValidationException("Impossible de supprimer le manipulateur radio car il a un rdv actif!");
        }
        if(!manipulateurDao.existsById(id)){
            throw new EntiteIntrouvableException("le manip radio ayant l'id"+id+" n'existe pas");
        }
        manipulateurDao.delete(id);

       
    }
    @Override
    public ManipulateurRadio rechercher(String id) throws EntiteIntrouvableException {
        ManipulateurRadio m=manipulateurDao.findById(id);
        if(m==null){
            throw new EntiteIntrouvableException("le manipulateur radio ayant l'id "+id+" n'existe pas!");
        }
        return m;

    }
    @Override
    public List<ManipulateurRadio> lister() {
        return manipulateurDao.findAll();  
    }
    private void validerManipRadio(ManipulateurRadio manipulateurRadio)throws ValidationException{
        if(manipulateurRadio.getHabilitations()==null){
            throw new ValidationException("le manipulateurRadio doit avoir au moins une habilitation! ");

        }
        if(manipulateurRadio.getTarifHoraire()<=0){
            throw new ValidationException("le tarif horaire doit etre strictement superieure à 0!");
        }

    }
    
    

}