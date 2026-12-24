package Service;

import Entity.FactureMedicale;
import DAO.FactureDao;
import DAO.RdvDao;
import Entity.RendezVous;
import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;

import java.util.List;

import DAO.ExamenDao;
import Entity.Examen;
import DAO.PaiementDao;
import DAO.PatientDao;
import Entity.Patient;
import Entity.enums.StatutPaiement;
import Entity.Constantes;

public class FactureService {
    private final FactureDao factureDao ;
    private final RdvDao rdvDao ;
    private final ExamenDao examenDao ;
    private final PatientDao patientDao ;
    

    public FactureService(FactureDao factureDao, RdvDao rdvDao, ExamenDao examenDao, PatientDao patientDao) {
        this.factureDao = factureDao;
        this.rdvDao = rdvDao;
        this.examenDao = examenDao;
        this.patientDao = patientDao;
    }

    public FactureMedicale creerFacture(String idRdv) throws ValidationException, EntiteIntrouvableException, ConflitException {
        //trouver le rendez-vous correspondant à l'ID fourni
        RendezVous rdv = rdvDao.findById(idRdv);
        if (rdv == null) {
            throw new EntiteIntrouvableException("Le rendez-vous avec l'ID " + idRdv + " est introuvable.");
        }  
        if(rdv.getStatut().equals(StatutPaiement.REGLEE)){
            throw new ConflitException("La facture pour le rendez-vous avec l'ID " + idRdv + " a déjà été payée.");
        }
        for (FactureMedicale facture : factureDao.findAll()) {
            if (facture.getID_RDV().equals(idRdv)) {
                throw new ConflitException("Une facture existe déjà pour le rendez-vous avec l'ID " + idRdv + ".");
            }
        }
        Examen examen = examenDao.findById(rdv.getID_Examen());
        
        if (examen == null) {
            throw new EntiteIntrouvableException("L'examen avec l'ID " + rdv.getID_Examen() + " est introuvable.");
        }
        Patient patient = patientDao.findById(rdv.getId_Patient());
        if (patient == null) {
            throw new EntiteIntrouvableException("Le patient avec l'ID " + rdv.getId_Patient() + " est introuvable.");
        }
        double montantHT = examen.getTarifHT();
        double montantTTC = montantHT * (1 + Constantes.taux_tva); // Ajout de la TVA de 19%

        double partAssurance = 0;
        if(patient.getNumAssurance()!=0 ){
            partAssurance = montantTTC * Constantes.part_assurance; // 80% du montant TTC
        }
        double partPatient = montantTTC - partAssurance;
        FactureMedicale facture = new FactureMedicale();
        facture.setNumFacture(factureDao.findAll().size() + 1); // Génération d'un numéro de facture unique
        facture.setID_RDV(idRdv);
        facture.setID_Patient(rdv.getId_Patient());
        facture.setMontantHT(montantHT);
        facture.setMontantTTC(montantTTC);
        facture.setPartAssurance(partAssurance);
        facture.setPartPatient(partPatient);
        facture.setStatutPaiement(StatutPaiement.EN_ATTENTE);
        factureDao.save(facture);//sauvegarder 

        patient.setSoldeCompte(patient.getSoldeCompte()-partPatient);

        patientDao.update(patient);
        return facture;
    }
    

    public FactureMedicale getFacturesPatient(String cin) throws EntiteIntrouvableException, ValidationException {
        Patient patient = new PatientDao().findById(cin);
        if (patient == null) {
            throw new EntiteIntrouvableException("Le patient avec le CIN " + cin + " est introuvable.");
        }
        List<FactureMedicale> factures = factureDao.findByIdPatient(cin);
        if (factures.isEmpty()) {
            throw new EntiteIntrouvableException("Aucune facture trouvée pour le patient avec le CIN " + cin + ".");
        }
        return factures.get(0); // Retourne la première facture trouvée
    }


   

    


    public void validerFacture(FactureMedicale facture) throws ValidationException, EntiteIntrouvableException {
        if (facture == null) {
            throw new EntiteIntrouvableException("La facture ne peut pas être nulle.");
        }
        if(facture.getID_Patient()==null || facture.getID_RDV()==null){
            throw new ValidationException("L'ID du patient et l'ID du rendez-vous ne peuvent pas être nuls.");
        }
        if (facture.getNumFacture() <= 0) {
            throw new ValidationException("Le numéro de facture doit être supérieur à zéro.");
        }
        if (facture.getMontantHT() < 0) {
            throw new ValidationException("Le montant H.T. ne peut pas être négatif.");
        }
    }
    
    
}

