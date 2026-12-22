package Service;

import java.util.List;

import DAO.CompteRenduDao;
import DAO.RdvDao;

import Entity.CompteRenduMedical;
import Entity.RendezVous;
import Entity.enums.StatutRDV;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;

public class CompteRenduService {
    private CompteRenduDao compteRenduDao = new CompteRenduDao();
    private RdvDao rdvDao = new RdvDao();
    
    public void CompteRenduParRdv(String idRdv) throws EntiteIntrouvableException, ValidationException {
        List<CompteRenduMedical> compteRendus = compteRenduDao.findAll();
        for (CompteRenduMedical compteRendu : compteRendus) {
            if (compteRendu.getID_RDV().equals(idRdv)) {
                validerCompteRendu(compteRendu);
                System.out.println(compteRendu.toString());
            }
        }
        throw new EntiteIntrouvableException("Le compte rendu médicale associée au rendez-vous est introuvable");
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
            throw new ValidationException("Le rendez-vous associé au compte rendu médical doit être terminé");
        }
    }
}
