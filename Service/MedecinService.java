package Service;

import Entity.MedecinRadiologue;
import Entity.RendezVous;
import Entity.enums.StatutRDV;

import DAO.MedecinDao;
import DAO.RdvDao;

import Service.ExceptionsServices.ValidationException;
import Service.ExceptionsServices.EntiteIntrouvableException;

import java.util.List;
import util.*;
 

public class MedecinService implements CRUDService<MedecinRadiologue>{

    private final MedecinDao medecinDao;
    private final RdvDao rdvDao;

    //constructeur 
    public MedecinService(MedecinDao medecinDao ,RdvDao rdvDao){
        this.medecinDao=medecinDao;
        this.rdvDao=rdvDao;

    }


    // CRUD 
    @Override
    public void ajouter(MedecinRadiologue medecin) throws ValidationException{

        //generation de l'ID
        String id=IdGenerator.genererIdString(
            "MED", 
            medecinDao.findAll(), 
            MedecinRadiologue::getID_Medecin
        );
        medecin.setID_Medecin(id);
        
        validerMedecin(medecin);// on va verifier la validite du medecin qui est en parametre
        // Un même medecin ne doit pas etre ajoute deux fois avec le meme CIN.
        for (MedecinRadiologue existing : medecinDao.findAll()) {
            if (existing.getCIN() == medecin.getCIN()) {
                throw new ValidationException("Un medecin avec ce CIN existe dejà.");
            }
        }

        if(medecinDao.existsById(medecin.getID_Medecin()))
            throw new ValidationException("le medecin associe à l'ID "+medecin.getID_Medecin()+" existe dejà .");
        medecinDao.save(medecin);
    }

    @Override
    public void modifier(String id,MedecinRadiologue medecin) throws EntiteIntrouvableException,ValidationException{
        
        validerMedecin(medecin);// on va verifier la validite du medecin qui est en parametre

        MedecinRadiologue medecinRadiologue = medecinDao.findById(id);
        // si le medecin n'existe pas
        if (medecinRadiologue == null){
            throw new EntiteIntrouvableException("le medecin est introuvable : " +id);
        }
        //on garde le mm id
        medecin.setID_Medecin(id);
         medecinDao.update(medecin);

    }

    @Override
    public void supprimer(String id) throws ValidationException,EntiteIntrouvableException {
        List<RendezVous> listeRdv= rdvDao.findAll();//donne la liste des rendez vous
        boolean RDVactif=false;

        for(RendezVous rdv: listeRdv){
            if(rdv.getID_Medecin().equals(id) && rdv.getStatut() != StatutRDV.ANNULE){
                RDVactif=true;
                break;//il existe un rendez vous donc on ne peut pas supprimer le medecin
            }
        }
        // on a trouver que le medecin possede des rendez vous donc on a bloque la suppression .
        if( RDVactif==true){
            throw new ValidationException("Impossible de supprimer ce medecin car il a un rendez vous actif");
        }

        boolean supprime=medecinDao.delete(id);//la suppression du medecin

        //juste une simple verification si le DAO 
        if (supprime == false) {
            throw new EntiteIntrouvableException("Medecin introuvable pour suppression.");
        }
    }

    @Override
    public java.util.List<MedecinRadiologue> lister() {
        return medecinDao.findAll();
    }

    @Override
    public MedecinRadiologue rechercher(String id) throws EntiteIntrouvableException{
        MedecinRadiologue medecin = medecinDao.findById(id);
        if (medecin == null) {
            throw new EntiteIntrouvableException("Medecin introuvable : " + id);
        }
        return medecin;
    }


    // on doit verifier la validite des attributs du medecin et cette methode affiche les exceptions 
    private void validerMedecin(MedecinRadiologue m) throws ValidationException {
        if (m.getCIN() <10000000 || m.getCIN()>99999999 )
            throw new ValidationException("Le CIN du medecin est obligatoire et comporte 8 chiffres.");
        if( m.getNom() == null || m.getPrenom() == null  )
            throw new ValidationException("Le nom et le prenom ne peuvent pas être vides.");
        if(m.getSpecialite() ==null)
            throw new ValidationException("le medecin doit avoir une specialite");
        if(m.getTarifPourcentageActe() <0 || m.getTarifPourcentageActe()>1)
            throw new ValidationException("le pourcentage tarifaire doit etre entre 0 et 1 ");

    }

}