package Service;



import DAO.CompteRenduDao;
import DAO.RdvDao;

import Entity.CompteRenduMedical;
import Entity.RendezVous;
import Entity.enums.StatutRDV;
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
