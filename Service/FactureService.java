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

public class FactureService implements CRUDService<FactureMedicale> {
    private FactureDao factureDao = new FactureDao();
    private RdvDao rdvDao = new RdvDao();
    private ExamenDao examenDao = new ExamenDao();
    
    @Override
    public void ajouter(FactureMedicale factureMedicale) throws EntiteIntrouvableException, ValidationException, ConflitException {
        validerFacture(factureMedicale);
        if(factureDao.findById(String.valueOf(factureMedicale.getNumFacture()))!=null){
            throw new ConflitException("Le numéro de facture existe déjà, impossible d'ajouter une nouvelle facture.");
        }
    }
    @Override
    public void modifier(String id, FactureMedicale factureMedicale) throws EntiteIntrouvableException, ValidationException {
        FactureMedicale facture = rechercher(id);
        validerFacture(facture);
        if (facture == null) {
            throw new EntiteIntrouvableException("La facture avec l'ID " + id + " est introuvable.");
        }
        factureDao.update(factureMedicale);
    }
    @Override
    public void supprimer(String id) throws ValidationException, EntiteIntrouvableException {
        FactureMedicale facture = rechercher(id);
        validerFacture(facture);
        boolean supprime = factureDao.delete(id);
        if (!supprime) {
            throw new EntiteIntrouvableException("La facture avec l'ID " + id + " est introuvable.");
        }
    }
    @Override
    public FactureMedicale rechercher(String id) throws EntiteIntrouvableException ,ValidationException {
        FactureMedicale facture = factureDao.findById(id);
        validerFacture(facture);
        return facture;
    }
    @Override
    public List<FactureMedicale> lister() {
        return factureDao.findAll();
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

