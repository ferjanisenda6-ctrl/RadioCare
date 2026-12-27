package Service;
import Entity.Paiement;
import Entity.FactureMedicale;
import Entity.Patient;
import Entity.enums.ModePaiement;
import Entity.enums.StatutPaiement;
import DAO.PaiementDao;
import DAO.FactureDao;
import DAO.PatientDao;
import Service.ExceptionsServices.ValidationException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import java.time.LocalDate;
import util.IdGenerator;
import java.util.List;

public class PaiementService {
    private final PaiementDao paiementDao;
    private final FactureDao factureDao;
    private final PatientDao patientDao;
    public PaiementService(PaiementDao paiementDao, FactureDao factureDao, PatientDao patientDao) {
        this.paiementDao = paiementDao;
        this.factureDao = factureDao;
        this.patientDao = patientDao;
    }
    public Paiement enregistrerPaiment(int numFacture,double montantRecu,ModePaiement modePaiement, String referencePreuve) throws ValidationException,EntiteIntrouvableException{
        //1.validations
        if(montantRecu<=0){
            throw new ValidationException("le montant recu doit etre superieur strictement a 0!");
        }
        if(modePaiement==null){
            throw new ValidationException("le mode de paiement ne peut pas etre null!");
        }
        if( referencePreuve==null ||referencePreuve.isBlank()){
            throw new ValidationException("la reference textuelle preuve ne doit etre nulle");
        }
        if(!referencePreuve.startsWith("PRV-")){
            throw new ValidationException("la reference textuelle de la preuve doit respecter le format PRV-! ");
        }
        //2.verifier la facture(existance et statut)
        FactureMedicale facture=factureDao.findById(String.valueOf(numFacture));
        if(facture==null){
            throw new EntiteIntrouvableException("la facture "+numFacture+" est introuvable");
        }
         if(facture.getStatutPaiement()==StatutPaiement.REGLEE){
            throw new ValidationException("la facture est deja reglee");
        }
        //3.verifier le patient avant d'enregistrer
        Patient patient=patientDao.findById(facture.getID_Patient());
        if(patient==null){
            throw new EntiteIntrouvableException("le patient "+facture.getID_Patient()+" ets introuvable!");
        }
        //4.calcul le deja paye et verifier que le montantRecu<=le reste a payer
        List<Paiement> paiements=paiementDao.findAll();
        double totalDejaPaye=0.0;
        for(Paiement P:paiements){
            if(P.getNumFacture()==numFacture){
                totalDejaPaye+=P.getMontantRecu();
            }
        }
        double resteAPayer=facture.getPartPatient()-totalDejaPaye;
        if(montantRecu> resteAPayer){
            throw new ValidationException("Montant superieur au reste a payer");
        }
       
        //5.creer le paiement et le sauvegarder
        Paiement paiement=new Paiement(
            IdGenerator.genererIdString("PAI",paiements,Paiement::getID_Paiement),
            numFacture,
            LocalDate.now(),
            montantRecu,
            modePaiement,
            referencePreuve

        );
        paiementDao.save(paiement);

        //6.metre a jour le solde de patient
        patient.setSoldeCompte(patient.getSoldeCompte()-montantRecu);
        patientDao.update(patient);

        //7.Passer la facture a reglle si totalement payee
        if(totalDejaPaye+montantRecu>=facture.getPartPatient()){
            facture.setStatutPaiement(StatutPaiement.REGLEE);
            factureDao.update(facture);
        }
        return paiement;
    }
    

}
