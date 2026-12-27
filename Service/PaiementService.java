package Service;

import DAO.PaiementDao;
import DAO.FactureDao;
import DAO.PatientDao;
import Entity.Paiement;
import Entity.FactureMedicale;
import Entity.Patient;
import Entity.enums.ModePaiement;
import Entity.enums.StatutPaiement;
import Service.ExceptionsServices.ValidationException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import util.IdGenerator;

import java.time.LocalDate;
import java.util.List;

public class PaiementService implements CRUDService<Paiement> {
    private final PaiementDao paiementDao;
    private final FactureDao factureDao;
    private final PatientDao patientDao;

    public PaiementService(PaiementDao paiementDao, FactureDao factureDao,
            PatientDao patientDao) {
        this.paiementDao = paiementDao;
        this.factureDao = factureDao;
        this.patientDao = patientDao;
    }

    @Override
    public void ajouter(Paiement paiement)
            throws ValidationException, EntiteIntrouvableException {
        validerPaiement(paiement);

        FactureMedicale facture =
                factureDao.findById(String.valueOf(paiement.getNumFacture()));
        if (facture == null) {
            throw new EntiteIntrouvableException(
                    "La facture " + paiement.getNumFacture() + " est introuvable");
        }
        if (facture.getStatutPaiement() == StatutPaiement.REGLEE) {
            throw new ValidationException("La facture est deja reglee");
        }

        double totalDejaPaye = getTotalPaye(paiement.getNumFacture());
        double resteAPayer = facture.getPartPatient() - totalDejaPaye;
        if (paiement.getMontantRecu() > resteAPayer) {
            throw new ValidationException("Montant superieur au reste a payer");
        }

        if (paiement.getID_Paiement() == null
                || paiement.getID_Paiement().isBlank()) {
            paiement.setID_Paiement(IdGenerator.genererIdString(
                    "PAI",
                    paiementDao.findAll(),
                    Paiement::getID_Paiement));
        }

        paiementDao.save(paiement);

        Patient patient = patientDao.findById(facture.getID_Patient());
        if (patient == null) {
            throw new EntiteIntrouvableException(
                    "Le patient " + facture.getID_Patient() + " est introuvable");
        }

        patient.setSoldeCompte(
                patient.getSoldeCompte() - paiement.getMontantRecu());
        patientDao.update(patient);

        if (totalDejaPaye + paiement.getMontantRecu()
                >= facture.getPartPatient()) {
            facture.setStatutPaiement(StatutPaiement.REGLEE);
            factureDao.update(facture);
        }
    }

    @Override
    public Paiement rechercher(String id)
            throws EntiteIntrouvableException {
        Paiement paiement = paiementDao.findById(id);
        if (paiement == null) {
            throw new EntiteIntrouvableException(
                    "Le paiement " + id + " est introuvable");
        }
        return paiement;
    }
    

    @Override
    public List<Paiement> lister() {
        return paiementDao.findAll();
    }

    @Override
    public void modifier(String id, Paiement nouveauPaiement)
            throws ValidationException, EntiteIntrouvableException {
        Paiement ancien = rechercher(id);
        validerPaiement(nouveauPaiement);
        nouveauPaiement.setID_Paiement(id);

        FactureMedicale facture =
                factureDao.findById(String.valueOf(nouveauPaiement.getNumFacture()));
        if (facture == null) {
            throw new EntiteIntrouvableException(
                    "La facture " + nouveauPaiement.getNumFacture()
                            + " est introuvable");
        }

        double totalSansAncien =
                getTotalPaye(nouveauPaiement.getNumFacture())
                        - ancien.getMontantRecu();
        if (totalSansAncien + nouveauPaiement.getMontantRecu()
                > facture.getPartPatient()) {
            throw new ValidationException(
                    "Montant superieur au reste a payer");
        }

        Patient patient = patientDao.findById(facture.getID_Patient());
        if (patient == null) {
            throw new EntiteIntrouvableException(
                    "Le patient " + facture.getID_Patient()
                            + " est introuvable");
        }

        patient.setSoldeCompte(
                patient.getSoldeCompte()
                        + ancien.getMontantRecu()
                        - nouveauPaiement.getMontantRecu());
        patientDao.update(patient);
        paiementDao.update(nouveauPaiement);

        double nouveauTotal =
                totalSansAncien + nouveauPaiement.getMontantRecu();
        facture.setStatutPaiement(
                nouveauTotal >= facture.getPartPatient()
                        ? StatutPaiement.REGLEE
                        : StatutPaiement.EN_ATTENTE);
        factureDao.update(facture);
    }

    @Override
    public void supprimer(String id)
            throws ValidationException, EntiteIntrouvableException {
        Paiement paiement = rechercher(id);
        FactureMedicale facture =
                factureDao.findById(String.valueOf(paiement.getNumFacture()));
        if (facture == null) {
            throw new EntiteIntrouvableException(
                    "La facture " + paiement.getNumFacture()
                            + " est introuvable");
        }

        if (!paiementDao.delete(id)) {
            throw new EntiteIntrouvableException(
                    "Impossible de supprimer le paiement " + id);
        }

        Patient patient = patientDao.findById(facture.getID_Patient());
        if (patient == null) {
            throw new EntiteIntrouvableException(
                    "Le patient " + facture.getID_Patient()
                            + " est introuvable");
        }

        patient.setSoldeCompte(
                patient.getSoldeCompte() + paiement.getMontantRecu());
        patientDao.update(patient);

        facture.setStatutPaiement(StatutPaiement.EN_ATTENTE);
        factureDao.update(facture);
    }

    public void enregistrerPaiment(int numFacture, double montantRecu,
            ModePaiement modePaiement, String referencePreuve)
            throws ValidationException, EntiteIntrouvableException {
        Paiement paiement = new Paiement(
                null,
                numFacture,
                LocalDate.now(),
                montantRecu,
                modePaiement,
                referencePreuve);
        ajouter(paiement);
    }

    private double getTotalPaye(int numFacture) {
        double total = 0.0;
        for (Paiement paiement : paiementDao.findAll()) {
            if (paiement.getNumFacture() == numFacture) {
                total += paiement.getMontantRecu();
            }
        }
        return total;
    }

    private void validerPaiement(Paiement paiement)
            throws ValidationException {
        if (paiement == null) {
            throw new ValidationException("Le paiement est obligatoire");
        }
        if (paiement.getMontantRecu() <= 0) {
            throw new ValidationException(
                    "Le montant recu doit etre strictement superieur a 0");
        }
        if (paiement.getModePaiement() == null) {
            throw new ValidationException("Le mode de paiement est obligatoire");
        }
        if (paiement.getReferenceTextuellePreuve() == null
                || paiement.getReferenceTextuellePreuve().isBlank()) {
            throw new ValidationException(
                    "La reference textuelle est obligatoire");
        }
        if (!paiement.getReferenceTextuellePreuve().startsWith("PRV-")) {
            throw new ValidationException(
                    "La reference textuelle doit commencer par PRV-");
        }
    }
}
