package Service;
import Entity.SalleRadiologie;
import Entity.enums.StatutEquip;
import Entity.enums.StatutRDV;
import Entity.EquipementImagerie;
import Entity.RendezVous;
import Entity.Examen;

import DAO.SalleDao;
import DAO.EquipementDao;
import DAO.ExamenDao;
import DAO.RdvDao;

import Service.ExceptionsServices.*;
import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;


import java.time.*;
import java.util.ArrayList;
import java.util.List;

public class SalleService implements CRUDService<SalleRadiologie>{
    private final SalleDao salleDao;
    private final EquipementDao equipementDao;
    private final ExamenDao examenDao;
    private final RdvDao rdvDao;

    public SalleService(SalleDao salleDao, EquipementDao equipementDao, ExamenDao examenDao, RdvDao rdvDao) {
        this.salleDao = salleDao;
        this.equipementDao = equipementDao;
        this.examenDao = examenDao;
        this.rdvDao = rdvDao;
    }
    
    public void validerSalle(SalleRadiologie salle)throws ValidationException,EntiteIntrouvableException{
        if(salle==null){
            throw new ValidationException("la salle ne peut pas etre nulle!");
        }
        if(salle.getNumeroEtage()<0){
            throw new ValidationException("l'etage doit etre superieur ou egale a 0!");
        }
        String eqId=salle.getIDEquipementAttribue();
        if(eqId!=null && !equipementDao.existsById(eqId)){
            throw new EntiteIntrouvableException("l'equipement aynat l'id "+eqId+" est introuvable!");

        }

    }

    @Override
    public void ajouter(SalleRadiologie salle) throws ValidationException,EntiteIntrouvableException, ConflitException {
        validerSalle(salle);
        if(salleDao.existsById(salle.getId_Salle())){
            throw new ConflitException("la salle d'ID "+salle.getId_Salle()+" deja existe!");
        }
        salleDao.save(salle);

    }

    @Override
    public void modifier(String id, SalleRadiologie salle) throws EntiteIntrouvableException, ValidationException {
        validerSalle(salle);
        if(id==null || !salleDao.existsById(id)){
            throw new EntiteIntrouvableException("la salle d'id "+id+" est introuvable!");
        }
        salle.setId_Salle(id);
        salleDao.update(salle);

    }

    @Override
    public void supprimer(String id) throws ValidationException, EntiteIntrouvableException {
        List<RendezVous> rendezVous=rdvDao.findAll();
        for(RendezVous rdv:rendezVous){
            if(rdv.getId_Salle().equals(id) && rdv.getStatut()!=StatutRDV.ANNULE){
                throw new ValidationException("on ne peut pas supprimer la salle parce qu'elle admet un rdv non annule!");
            }
        }
        if(!salleDao.existsById(id)){
            throw new EntiteIntrouvableException("la salle n'existe pas!");
        }
        salleDao.delete(id);


        
    }

    @Override
    public SalleRadiologie rechercher(String id) throws EntiteIntrouvableException {
        SalleRadiologie salle=salleDao.findById(id);
        if(salle==null){
            throw new EntiteIntrouvableException("la salle "+id+" est introuvable!");
        }
        return salle;

    }

    @Override
    public List<SalleRadiologie> lister() {
        return salleDao.findAll();
    }
    
    //on verifie la disponibilite d'une salle fi date precise pour une duree bien precise
    public boolean estDisponible(String id,LocalDate date ,LocalTime debut,int dureeMinutes) throws EntiteIntrouvableException{
        if(id==null || !salleDao.existsById(id)){
            throw new EntiteIntrouvableException("la salle est introuvable!");
        }
        SalleRadiologie s=salleDao.findById(id);
        if(!s.isStatutDispo()){
            return false;//la salle n'est pas disponible
    
        }
        LocalTime fin=debut.plusMinutes(dureeMinutes);
        //on doit verifie qu'aucun rendez-vous ne chevauche a cette datte durant cette duree
        for(RendezVous rdv : rdvDao.findAll()){
            if(id.equals(rdv.getId_Salle()) && rdv.getDate().equals(date) && rdv.getStatut()==StatutRDV.PLANIFIEE){
                LocalTime finRdv=rdv.getHeureDebut().plusMinutes(rdv.getDureeMinutes());
                boolean chevauchement=debut.isBefore(finRdv) && fin.isAfter(rdv.getHeureDebut());
                if(chevauchement){
                    return false;
                }

            }

        }
        return true;

    }
    public boolean estConforme(SalleRadiologie salle) throws EntiteIntrouvableException{
        if(salle==null || salle.getId_Salle()==null || !salleDao.existsById(salle.getId_Salle())){
            throw new EntiteIntrouvableException("la salle est introuvable!");
        }
        EquipementImagerie equipement=equipementDao.findById(salle.getIDEquipementAttribue());
        if(equipement!=null  && equipement.getStatut()==StatutEquip.EN_SERVICE && salle.isNormeBlindagePlomb()){
            return true;
        }
        return false;

    }

    
    
    

}
