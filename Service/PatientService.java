package Service;

import DAO.PatientDao;
import DAO.RdvDao;
import Entity.Examen;
import Entity.FactureMedicale;
import Entity.FichePatient;
import Entity.Paiement;
import Entity.Patient;
import Entity.RendezVous;

import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import  Service.ExceptionsServices.ValidationException;

import DAO.PaiementDao;
import DAO.ExamenDao;


import DAO.FactureDao;

import java.util.ArrayList;
import java.util.List;



public class PatientService implements CRUDService<Patient> {
    private PatientDao patientDao=new PatientDao();
    private RdvDao rdvDao=new RdvDao();
    private FactureDao factureDao=new FactureDao();
    private PaiementDao paiementDao=new PaiementDao();
    private ExamenDao examenDao=new ExamenDao();
    @Override
    public void ajouter(Patient patient) throws ValidationException,ConflitException {
        if(patient==null || patient.getCIN_Matricule()==null || patient.getCIN_Matricule().isEmpty() ){
            throw new ValidationException("le CIN est obligatoire ");

        }
        if(patientDao.findById(patient.getCIN_Matricule())!=null){
            throw new ConflitException("le CIN du patient existe deja");

        }
        patientDao.save(patient); 
        
    }
    @Override
    public void modifier(String CIN ,Patient patient) throws EntiteIntrouvableException, ValidationException {
        if(patient==null || patient.getCIN_Matricule()==null || patient.getCIN_Matricule().isEmpty() ){
            throw new ValidationException("le CIN est obligatoire ");

        }
        if(rechercher(patient.getCIN_Matricule())==null){
            throw new EntiteIntrouvableException("le patient de cin "+CIN+" est intouvable");
        }
        patientDao.update(patient);

    }

    
    @Override
    public void supprimer(String cin) throws EntiteIntrouvableException, ValidationException {
        if(cin==null || cin.isEmpty()){
            throw new ValidationException("le CIN est obligatoire ");
        }
        boolean supprime=patientDao.delete(cin);
        if(!supprime){
            throw new EntiteIntrouvableException("impossible de supprimer, patient "+cin+" est introuvable");
        }
    }
    @Override
    public Patient rechercher(String cin) throws EntiteIntrouvableException {
        Patient patient = patientDao.findById(cin);
        if (patient == null) {
            throw new EntiteIntrouvableException("le patient avec CIN = " + cin + " n'existe pas dans le système.");
        }
        return patient;
    }
    @Override
    public List<Patient> lister() {
        return patientDao.findAll();
        
    }

    //fonctionnalite complete F: Fiche complete du patient
    public FichePatient getficheComplete(String id) throws EntiteIntrouvableException{
        Patient patient=rechercher(id);
        if(patient ==null){
            throw new EntiteIntrouvableException("le patient est introuvable");
        
        }

        //historique des examens realisees a travers les rendezvous du patient
        List <Examen> historiqueExamens=new ArrayList<>();
        List <RendezVous> rdvs=rdvDao.findAll();
        for(int i=0;i<rdvs.size();i++){
            RendezVous rdv=rdvs.get(i);
            if(rdv.getId_Patient().equals(id)){
                Examen ex=examenDao.findById(rdv.getID_Examen());
                if(ex!=null){
                    historiqueExamens.add(ex);
                }

            }
        }
        //calcul du montant globale et part assurance 
        double totalFacture=0;
        double totalAssurence=0;
        List<FactureMedicale> factures=factureDao.findAll();
        for(FactureMedicale f : factures){
            if(f.getID_Patient().equals(id)){
                totalFacture+=f.getMontantTTC();
                totalAssurence+=f.getPartAssurance();
               
                
            }
        }

        //calcul du montant reglee
        double montantRegle=0;
        List<Paiement> paiements=paiementDao.findAll();
        for(int i=0;i<paiements.size();i++){
            montantRegle+=paiements.get(i).getMontantRecu();
        }

        //nombre de redez vous du patient 
        int nbRdv=0;
        for(RendezVous rdvp : rdvs){
            if(rdvp.getId_Patient().equals(id))
                nbRdv+=1;
        }

        //nombre de redez vous du patient 
        int nbfacture=0;
        int totalPatient=0;
        List<FactureMedicale> facturesPatients = new ArrayList<>();
        for(FactureMedicale factureP : factures){
            if(factureP.getID_Patient().equals(id)){
                nbfacture+=1;
                totalPatient+=factureP.getPartPatient();
                facturesPatients.add(factureP);
            }
        }

        return  new FichePatient(patient.getCIN_Matricule(),patient.getNom(),patient.getPrenom(),patient.getTelephone(),nbRdv,nbfacture,totalFacture,totalAssurence,totalPatient,totalPatient-montantRegle,facturesPatients,patient.getHistoriqueExamensIDs());

    }
    //code terminée 

}
