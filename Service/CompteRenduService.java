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

public class CompteRenduService {
    private final CompteRenduDao compteRenduDao;
    private final RdvDao rdvDao;

    public CompteRenduService(CompteRenduDao compteRenduDao, RdvDao rdvDao) {
        this.compteRenduDao = compteRenduDao;
        this.rdvDao = rdvDao;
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
        
        //generation de l'id
        String id = IdGenerator.genererIdString(
                "CRD",
                compteRenduDao.findAll(),
                CompteRenduMedical::getID_CompteRenduMedical
        );
        compteRendu.setID_CompteRenduMedical(id);

        compteRendu.setID_CompteRenduMedical("CR-" + System.currentTimeMillis());
        compteRendu.setID_RDV(idRdv);
        compteRendu.setDate(LocalDate.now());
        compteRendu.setRefOrdonnanceTextuelle(ordonnance);
        compteRendu.setTranscriptionDiagnosticTextuel(diagnostic);
        compteRendu.setCodeResultat(code);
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
