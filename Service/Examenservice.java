package Service;

import Entity.Examen;
import Entity.RendezVous;
import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;

import java.util.List;
import util.IdGenerator;
import DAO.ExamenDao;
import DAO.RdvDao;



public class Examenservice implements CRUDService<Examen> {
    private final ExamenDao examenDao;
    private final RdvDao rdvDao;

    
    public Examenservice(ExamenDao examenDao, RdvDao rdvDao) {
        this.examenDao = examenDao;
        this.rdvDao = rdvDao;
    }

    public Examenservice(ExamenDao examenDao) {
        this(examenDao, new RdvDao());
    }

    @Override
    public void ajouter(Examen examen) throws ValidationException, ConflitException {
        //generation de l'id dans la couche service:
        String id=IdGenerator.genererIdString("EXAM", examenDao.findAll(), Examen::getID_Examen);
        examen.setID_Examen(id);
        validerExamen(examen);
        if(examenDao.findById(examen.getID_Examen())!=null){
            throw new ConflitException("l'ID de l'examen existe deja donc impossible d'ajouter un nouveau rendez-vous pour cet examen");
        }
        examenDao.save(examen);
    }
    
    @Override
    public void modifier(String id, Examen examen) throws EntiteIntrouvableException, ValidationException {        validerExamen(examen);
        if(rechercher(id)==null){
            throw new EntiteIntrouvableException("l'examen avec l'ID "+id+" est introuvable");
        }
        examenDao.update(examen);
    }

    @Override
    public void supprimer(String id) throws ValidationException, EntiteIntrouvableException {
        validerExamen(rechercher(id));
        List<RendezVous> rendezVous = rdvDao.findAll();
        for (RendezVous rdv : rendezVous) {
            if(rdv.getID_Examen().equals(id) && rdv.getStatut() != Entity.enums.StatutRDV.ANNULE) {
                throw new ValidationException("Impossible de supprimer l'examen car il est associe à un rendez-vous actif.");
            }
        }
        boolean supprime = examenDao.delete(id);
        if (!supprime) {
            throw new EntiteIntrouvableException("l'examen avec l'ID " + id + " est introuvable");
        }
    }

    @Override
    public Examen rechercher(String id) throws EntiteIntrouvableException {
        Examen examen=examenDao.findById(id);
        if(examen==null){
            throw new EntiteIntrouvableException("l'examen avec l'ID "+id+" est introuvable");
        }
        return examen;
    }

    @Override
    public List<Examen> lister() {
        return examenDao.findAll();
    }

    public void tarifExamen(String idExamen, double nouveauTarif) throws EntiteIntrouvableException, ValidationException {
        Examen examen = rechercher(idExamen);
        if (examen == null) {
            throw new EntiteIntrouvableException("L'examen avec l'ID " + idExamen + " est introuvable.");
        }
        validerExamen(examen);
        if (nouveauTarif < 0) {
            throw new ValidationException("Le tarif ne peut pas être negatif.");
        }
        examen.setTarifHT(nouveauTarif);
        examenDao.update(examen);
        
    }

    public void dureeExamen(String idExamen, int nouvelleDuree) throws EntiteIntrouvableException, ValidationException {
        Examen examen = rechercher(idExamen);
        if (examen == null) {
            throw new EntiteIntrouvableException("L'examen avec l'ID " + idExamen + " est introuvable.");
        }
        if (nouvelleDuree <= 0) {
            throw new ValidationException("La duree doit être superieure à zero.");
        }
        validerExamen(examen);
        examen.setDureeMinutes(nouvelleDuree);
        examenDao.update(examen);
    }

    public void validerExamen(Examen examen) throws ValidationException {
        if (examen == null) {
            throw new ValidationException("L'examen ne peut pas être nul.");
        }
        if (examen.getID_Examen() == null || examen.getID_Examen().isEmpty()) {
            throw new ValidationException("L'ID de l'examen est obligatoire.");
        }
        if (examen.getTarifHT() < 0) {
            throw new ValidationException("Le tarif ne peut pas être negatif.");
        }
        if (examen.getDureeMinutes() <= 0) {
            throw new ValidationException("La duree doit être superieure à zero.");
        }
    }
}