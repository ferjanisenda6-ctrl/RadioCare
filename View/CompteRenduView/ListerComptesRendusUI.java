package View.CompteRenduView;

import java.util.List;

import Controller.FacturationController;
import Entity.CompteRenduMedical;

public class ListerComptesRendusUI {
    public void afficher(FacturationController controller) {
        List<CompteRenduMedical> comptesRendus =
                controller.listerComptesRendus();

        System.out.println("**** LISTE DES COMPTES RENDUS ****");
        if (comptesRendus.isEmpty()) {
            System.out.println("Aucun compte rendu enregistre.");
            return;
        }

        for (CompteRenduMedical compteRendu : comptesRendus) {
            RechercheCompteRenduUI.afficherCompteRendu(compteRendu);
        }
    }
}
