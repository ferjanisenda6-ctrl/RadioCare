package Service;

import DAO.FactureDao;
import DAO.PaiementDao;
import Entity.FactureMedicale;
import Entity.Paiement;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class ComptabiliteService {
    private final FactureDao factureDao;
    private final PaiementDao paiementDao;
    private final RemunerationService remunerationService;
    private final EquipementService equipementService;

    public ComptabiliteService(FactureDao factureDao, PaiementDao paiementDao,
            RemunerationService remunerationService, EquipementService equipementService) {
        this.factureDao = factureDao;
        this.paiementDao = paiementDao;
        this.remunerationService = remunerationService;
        this.equipementService = equipementService;
    }

    public String bilanMensuel(YearMonth mois) {
        double recettesPatients = 0;
        double recettesAssurances = 0;
        double tvaCollectee = 0;

        for (Paiement paiement : paiementDao.findAll()) {
            if (paiement.getDatePaiement() != null
                    && YearMonth.from(paiement.getDatePaiement()).equals(mois)) {
                recettesPatients += paiement.getMontantRecu();
            }
        }
        for (FactureMedicale facture : factureDao.findAll()) {
            if (facture.getID_RDV() != null) {
                recettesAssurances += facture.getPartAssurance();
                tvaCollectee += facture.getMontantTTC() - facture.getMontantHT();
            }
        }

        double honoraires = remunerationService.totalHonorairesMois(mois);
        double salaires = remunerationService.totalSalairesMois(mois);
        double depenses = honoraires + salaires;
        double resultat = recettesPatients + recettesAssurances - depenses;

        return "Mois : " + mois
                + " | Recettes patients : " + recettesPatients
                + " | Recettes assurances : " + recettesAssurances
                + " | Honoraires : " + honoraires
                + " | Salaires : " + salaires
                + " | TVA collectée : " + tvaCollectee
                + " | Résultat : " + resultat;
    }
}
