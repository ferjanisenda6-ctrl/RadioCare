package View.FacturationView;

import Controller.FacturationController;
import Entity.Paiement;

public class ListerPaiementsUI {
    public void afficher(FacturationController controller) {
        for (Paiement paiement : controller.listerPaiements()) {
            System.out.println(paiement);
        }
    }
}
