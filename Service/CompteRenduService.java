package Service;



import DAO.CompteRenduDao;
import DAO.RdvDao;

import Entity.CompteRenduMedical;
import Entity.RendezVous;
import Entity.enums.StatutRDV;
import Entity.enums.CodeResultat;
import DAO.PaiementDao;
import java.time.LocalDate;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;

public class CompteRenduService {
    private final CompteRenduDao compteRenduDao;
    private final RdvDao rdvDao;

    public CompteRenduService(CompteRenduDao compteRenduDao, RdvDao rdvDao) {
        this.compteRenduDao = compteRenduDao;
        this.rdvDao = rdvDao;
    }

    public CompteRenduMedical CompteRenduParRdv(String idRdv) throws EntiteIntrouvableException, ValidationException {
        CompteRenduMedical compteRendu = compteRenduDao.findByIdRdv(idRdv);
        validerCompteRendu(compteRendu);
        return compteRendu;
    }

    public void creerPourRdv(String idRdv, String ordonnance, String diagnostic, CodeResultat code)
            throws EntiteIntrouvableException, ValidationException {
        if (compteRenduDao.findByIdRdv(idRdv) != null) {
            throw new ValidationException("Un compte rendu existe déjà pour ce rendez-vous.");
        }
        RendezVous rdv = rdvDao.findById(idRdv);
        if (rdv == null) {
            throw new EntiteIntrouvableException("Le rendez-vous est introuvable.");
        }
        if (rdv.getStatut() != StatutRDV.EN_COURS && rdv.getStatut() != StatutRDV.REALISE) {
            throw new ValidationException("Le rendez-vous doit être en cours ou réalisé.");
        }
        if (ordonnance == null || !ordonnance.startsWith("ORD-")) {
            throw new ValidationException("La référence de l'ordonnance doit commencer par ORD-.");
        }
        CompteRenduMedical compteRendu = new CompteRenduMedical();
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
            throw new ValidationException("Le compte rendu médical ne peut pas être nul");
        }
        RendezVous rendezVous = rdvDao.findById(compteRendu.getID_RDV());
        if (rendezVous == null) {
            throw new EntiteIntrouvableException("Le rendez-vous associé au compte rendu médical est introuvable");
        }
        if (rendezVous.getStatut() == StatutRDV.PLANIFIEE || rendezVous.getStatut() == StatutRDV.ANNULE) {
            throw new ValidationException("Le rendez-vous associé au compte rendu médical doit être en cours ou terminé");
        }
    }
}
