package Service;



import DAO.CompteRenduDao;
import DAO.RdvDao;

import Entity.CompteRenduMedical;
import Entity.RendezVous;
import Entity.enums.StatutRDV;
import Entity.enums.CodeResultat;

import java.time.LocalDate;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;
import util.IdGenerator;
import java.util.List;

public class CompteRenduService implements CRUDService<CompteRenduMedical> {
    private final CompteRenduDao compteRenduDao;
    private final RdvDao rdvDao;

    public CompteRenduService(CompteRenduDao compteRenduDao, RdvDao rdvDao) {
        this.compteRenduDao = compteRenduDao;
        this.rdvDao = rdvDao;
    }

    @Override
    public void ajouter(CompteRenduMedical compteRendu)throws EntiteIntrouvableException, ValidationException {
        //generation de l'id:
        String id=IdGenerator.genererIdString("CRD",compteRenduDao.findAll(),CompteRenduMedical::getID_CompteRenduMedical);
        compteRendu.setID_CompteRenduMedical(id);
        validerCompteRendu(compteRendu);
        if (compteRenduDao.findByIdRdv(compteRendu.getID_RDV()) != null) {
            throw new ValidationException(
                    "Un compte rendu existe deja pour ce rendez-vous");
        }
        if (compteRendu.getRefOrdonnanceTextuelle() == null
                || !compteRendu.getRefOrdonnanceTextuelle().startsWith("ORD-")) {
            throw new ValidationException(
                    "La reference de l'ordonnance doit commencer par ORD-");
        }
        if (compteRendu.getID_CompteRenduMedical() == null
                || compteRendu.getID_CompteRenduMedical().isBlank()) {
            compteRendu.setID_CompteRenduMedical(IdGenerator.genererIdString(
                    "CRD",
                    compteRenduDao.findAll(),
                    CompteRenduMedical::getID_CompteRenduMedical));
        }
        compteRendu.setDate(LocalDate.now());
        compteRenduDao.save(compteRendu);
    }

    @Override
    public CompteRenduMedical rechercher(String id)
            throws EntiteIntrouvableException, ValidationException {
        CompteRenduMedical compteRendu = compteRenduDao.findById(id);
        if (compteRendu == null) {
            throw new EntiteIntrouvableException(
                    "Le compte rendu " + id + " est introuvable");
        }
        validerCompteRendu(compteRendu);
        return compteRendu;
    }

    @Override
    public List<CompteRenduMedical> lister() {
        return compteRenduDao.findAll();
    }

    @Override
    public void modifier(String id, CompteRenduMedical compteRendu)
            throws EntiteIntrouvableException, ValidationException {
        if (compteRenduDao.findById(id) == null) {
            throw new EntiteIntrouvableException(
                    "Le compte rendu " + id + " est introuvable");
        }
        compteRendu.setID_CompteRenduMedical(id);
        validerCompteRendu(compteRendu);
        if (compteRendu.getRefOrdonnanceTextuelle() == null
                || !compteRendu.getRefOrdonnanceTextuelle().startsWith("ORD-")) {
            throw new ValidationException(
                    "La reference de l'ordonnance doit commencer par ORD-");
        }
        compteRenduDao.update(compteRendu);
    }

    @Override
    public void supprimer(String id)
            throws EntiteIntrouvableException, ValidationException {
        rechercher(id);
        if (!compteRenduDao.delete(id)) {
            throw new EntiteIntrouvableException(
                    "Impossible de supprimer le compte rendu " + id);
        }
    }

    public CompteRenduMedical getCompteRenduParRdv(String idRdv) throws EntiteIntrouvableException, ValidationException {
    if (idRdv == null ) {
        throw new ValidationException("L'ID du rendez-vous est obligatoire.");
    }
    CompteRenduMedical compteRendu = compteRenduDao.findByIdRdv(idRdv);
    if (compteRendu == null) {
        throw new EntiteIntrouvableException("Aucun compte rendu trouve pour le RDV : " + idRdv);
    }
    validerCompteRendu(compteRendu);
    return compteRendu;
    }

    public void creerPourRdv(String idRdv, String ordonnance, String diagnostic, CodeResultat code) throws EntiteIntrouvableException, ValidationException {
        
        if (compteRenduDao.findByIdRdv(idRdv) != null) {
            throw new ValidationException("Un compte rendu existe dejà pour ce rendez-vous.");
        }
        RendezVous rdv = rdvDao.findById(idRdv);
        if (rdv == null) {
            throw new EntiteIntrouvableException("Le rendez-vous est introuvable.");
        }
        if (rdv.getStatut() != StatutRDV.EN_COURS && rdv.getStatut() != StatutRDV.REALISE) {
            throw new ValidationException("Le rendez-vous doit être en cours ou realise.");
        }
        if (ordonnance == null || !ordonnance.startsWith("ORD-")) {
            throw new ValidationException("La reference de l'ordonnance doit commencer par ORD-.");
        }
        CompteRenduMedical compteRendu = new CompteRenduMedical();
        compteRendu.setID_RDV(idRdv);
        compteRendu.setDate(LocalDate.now());
        compteRendu.setRefOrdonnanceTextuelle(ordonnance);
        compteRendu.setTranscriptionDiagnosticTextuel(diagnostic);
        compteRendu.setCodeResultat(code);
        compteRendu.setID_CompteRenduMedical(IdGenerator.genererIdString(
                "CRD",
                compteRenduDao.findAll(),
                CompteRenduMedical::getID_CompteRenduMedical));
        compteRenduDao.save(compteRendu);
    }

    public void validerCompteRendu(CompteRenduMedical compteRendu) throws ValidationException ,EntiteIntrouvableException {
        if (compteRendu == null) {
            throw new ValidationException("Le compte rendu medical ne peut pas être nul");
        }
        RendezVous rendezVous = rdvDao.findById(compteRendu.getID_RDV());
        if (rendezVous == null) {
            throw new EntiteIntrouvableException("Le rendez-vous associe au compte rendu medical est introuvable");
        }
        if (rendezVous.getStatut() == StatutRDV.PLANIFIEE || rendezVous.getStatut() == StatutRDV.ANNULE) {
            throw new ValidationException("Le rendez-vous associe au compte rendu medical doit être en cours ou termine");
        }
    }
}