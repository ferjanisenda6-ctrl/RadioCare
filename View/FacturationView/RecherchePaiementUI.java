package View.FacturationView;

import java.util.Scanner;

import Controller.FacturationController;
import Entity.Paiement;

public class RecherchePaiementUI {
    public void afficher(FacturationController controller, Scanner clavier) {
        System.out.print("ID paiement : ");
        Paiement paiement =
                controller.rechercherPaiement(clavier.nextLine());
        if (paiement != null) {
            System.out.println(paiement);
        }
    }
}
