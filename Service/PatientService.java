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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;



public class PatientService implements CRUDService<Patient> {
    private final PatientDao patientDao;
    private final RdvDao rdvDao;
    private final FactureDao factureDao;
    private final PaiementDao paiementDao;
    private final ExamenDao examenDao;
    
    public PatientService(PatientDao patientDao, RdvDao rdvDao, FactureDao factureDao, PaiementDao paiementDao,
            ExamenDao examenDao) {
        this.patientDao = patientDao;
        this.rdvDao = rdvDao;
        this.factureDao = factureDao;
        this.paiementDao = paiementDao;
        this.examenDao = examenDao;
    }
    @Override
    public void ajouter(Patient patient) throws ValidationException,ConflitException {
        validerPatient(patient);
        if(patientDao.findById(patient.getCIN_Matricule())!=null){
            throw new ConflitException("le CIN du patient existe deja");

        }
        patientDao.save(patient); 
        
    }
    @Override
    public void modifier(String CIN ,Patient patient) throws EntiteIntrouvableException,ValidationException {
        validerPatient(patient);
        if(rechercher(CIN)==null){
            throw new EntiteIntrouvableException("le patient de cin "+CIN+"est intouvable");
        }
        patient.setCIN_Matricule(CIN);
        patientDao.update(patient);

    }

    
    @Override
    public void supprimer(String cin) throws EntiteIntrouvableException {
        for (RendezVous rdv : rdvDao.findAll()) {
            if (rdv.getId_Patient().equals(cin) && rdv.getStatut() != Entity.enums.StatutRDV.ANNULE) {
                throw new EntiteIntrouvableException("Impossible de supprimer le patient : il possède un rendez-vous actif.");
            }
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
    public void ajusterSolde(String cin, double montant) throws EntiteIntrouvableException {
        Patient patient = rechercher(cin);
        double nouveauSolde = patient.getSoldeCompte() + montant;
        if (nouveauSolde < 0) nouveauSolde = 0;
        patient.setSoldeCompte(nouveauSolde);
        patientDao.update(patient);
    }
    private void validerPatient(Patient patient)throws ValidationException{
        //1.on veut verifier que le cin doit etre  composé uniquement de 8 chiffres
        if(patient==null || patient.getCIN_Matricule()==null || !patient.getCIN_Matricule().matches("\\d{8}") ){
            throw new ValidationException("le CIN est obligatoire et doit etre compose de 8 chiffres!");
        }
        if(patient.getDateNaissance()==null || !patient.getDateNaissance().isBefore(LocalDate.now())){
            throw new ValidationException("la date de naissance doit etre dans le passe!");
        }
        if(patient.getNom()==null || patient.getPrenom()==null){
            throw new ValidationException("non et prenon doit etre non vides! ");
        }
        if(patient.getTelephone()==null || !patient.getTelephone().matches("\\d{8}")){
            throw new ValidationException("le numero de telephone doit etre compose par 8 chiffres!");

        }
        if(patient.getEmail()==null || !patient.getEmail().contains("@")){
            throw new ValidationException("l'email doit obligatoirement avoir le symbole @!");
        }
        if(patient.getSoldeCompte()<0){
            throw new ValidationException("le solde du compte doit etre positif!");
        }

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
            Paiement paiement = paiements.get(i);
            FactureMedicale facture = factureDao.findById(String.valueOf(paiement.getNumFacture()));
            if (facture != null && facture.getID_Patient().equals(id)) {
                montantRegle += paiement.getMontantRecu();
            }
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
    //code terminé

}