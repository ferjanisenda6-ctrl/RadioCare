package View.FacturationView;

import java.util.Scanner;

import Controller.FacturationController;

public class SupprimerPaiementUI {
    public void afficher(FacturationController controller, Scanner clavier) {
        System.out.print("ID paiement : ");
        String id = clavier.nextLine();
        System.out.print("Confirmer ? (oui / non) : ");
        String reponse = clavier.nextLine();

        if (reponse.equalsIgnoreCase("oui")) {
            System.out.println(controller.supprimerPaiement(id));
        } else {
            System.out.println("Suppression annulee.");
        }
    }
}
