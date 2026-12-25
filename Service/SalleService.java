package Service;

import DAO.ExamenDao;
import DAO.EquipementDao;
import DAO.RdvDao;
import DAO.SalleDao;
import Entity.Examen;
import Entity.EquipementImagerie;
import Entity.RendezVous;
import Entity.SalleRadiologie;
import Entity.enums.StatutEquip;
import Entity.enums.StatutRDV;
import Entity.enums.Type;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class SalleService implements CRUDService<SalleRadiologie> {
    private final SalleDao salleDao;
    private final EquipementDao equipementDao;
    private final RdvDao rdvDao;
    private final ExamenDao examenDao;

    public SalleService(SalleDao salleDao, EquipementDao equipementDao, RdvDao rdvDao, ExamenDao examenDao) {
        this.salleDao = salleDao;
        this.equipementDao = equipementDao;
        this.rdvDao = rdvDao;
        this.examenDao = examenDao;
    }

    @Override
    public void ajouter(SalleRadiologie salle) throws ValidationException {
        validerSalle(salle);
        if (salleDao.existsById(salle.getId_Salle())) {
            throw new ValidationException("Une salle existe déjà avec cet ID.");
        }
        salleDao.save(salle);
    }

    @Override
    public void modifier(String id, SalleRadiologie salle) throws EntiteIntrouvableException, ValidationException {
        validerSalle(salle);
        if (!salleDao.existsById(id)) {
            throw new EntiteIntrouvableException("La salle est introuvable : " + id);
        }
        salle.setId_Salle(id);
        salleDao.update(salle);
    }

    @Override
    public void supprimer(String id) throws ValidationException, EntiteIntrouvableException {
        if (!salleDao.existsById(id)) {
            throw new EntiteIntrouvableException("La salle est introuvable : " + id);
        }
        for (RendezVous rdv : rdvDao.findAll()) {
            if (rdv.getId_Salle().equals(id) && rdv.getStatut() != StatutRDV.ANNULE) {
                throw new ValidationException("Impossible de supprimer une salle utilisée par un rendez-vous.");
            }
        }
        salleDao.delete(id);
    }

    @Override
    public SalleRadiologie rechercher(String id) throws EntiteIntrouvableException {
        SalleRadiologie salle = salleDao.findById(id);
        if (salle == null) {
            throw new EntiteIntrouvableException("La salle est introuvable : " + id);
        }
        return salle;
    }

    @Override
    public List<SalleRadiologie> lister() {
        return salleDao.findAll();
    }

    public boolean estDisponible(String idSalle, LocalDate date, LocalTime heureDebut, int dureeMinutes,
            String idRdvIgnore) {
        SalleRadiologie salle = salleDao.findById(idSalle);
        if (salle == null || !salle.isStatutDispo()) {
            return false;
        }
        LocalTime fin = heureDebut.plusMinutes(dureeMinutes);
        for (RendezVous rdv : rdvDao.findAll()) {
            if (idRdvIgnore != null && idRdvIgnore.equals(rdv.getID_RDV())) continue;
            if (rdv.getStatut() == StatutRDV.ANNULE || !rdv.getDate().equals(date)) continue;
            if (rdv.getId_Salle().equals(idSalle)) {
                LocalTime finRdv = rdv.getHeureDebut().plusMinutes(rdv.getDureeMinutes());
                if (heureDebut.isBefore(finRdv) && rdv.getHeureDebut().isBefore(fin)) return false;
            }
        }
        return true;
    }

    public boolean estConforme(String idSalle, String idExamen) {
        SalleRadiologie salle = salleDao.findById(idSalle);
        Examen examen = examenDao.findById(idExamen);
        if (salle == null || examen == null) return false;

        EquipementImagerie equipement = equipementDao.findById(salle.getIDEquipementAttribue());
        if (equipement == null || equipement.getStatut() != StatutEquip.EN_SERVICE) return false;

        if (examen.getCodeActe() == null) return false;
        String code = examen.getCodeActe().toUpperCase();
        if (code.startsWith("IRM")) return equipement.getType() == Type.IRM;
        if (code.startsWith("SCAN")) return equipement.getType() == Type.SCANNER_CT;
        if (code.startsWith("RX")) return equipement.getType() == Type.TABLE_RX;
        if (code.startsWith("ECHO")) return equipement.getType() == Type.ECHOGRAPHIE;
        return true;
    }

    private void validerSalle(SalleRadiologie salle) throws ValidationException {
        if (salle == null || salle.getId_Salle() == null || salle.getId_Salle().trim().isEmpty()) {
            throw new ValidationException("L'identifiant de la salle est obligatoire.");
        }
        if (salle.getNumeroEtage() < 0) {
            throw new ValidationException("Le numéro d'étage doit être positif ou égal à zéro.");
        }
        if (salle.getIDEquipementAttribue() != null && !salle.getIDEquipementAttribue().trim().isEmpty()
                && !equipementDao.existsById(salle.getIDEquipementAttribue())) {
            throw new ValidationException("L'équipement attribué à la salle n'existe pas.");
        }
    }
}
