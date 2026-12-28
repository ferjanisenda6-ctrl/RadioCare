package View.CompteRenduView;

import java.util.Scanner;

import Controller.FacturationController;

public class SupprimerCompteRenduUI {
    public void afficher(FacturationController controller, Scanner clavier) {
        System.out.println("\n--- SUPPRIMER UN COMPTE RENDU ---");
        System.out.print("ID du compte rendu : ");
        String id = clavier.nextLine();

        System.out.print("Etes-vous sur ? (oui / non) : ");
        String reponse = clavier.nextLine();

        if (reponse.equalsIgnoreCase("oui")) {
            System.out.println(
                    controller.supprimerCompteRendu(id));
        } else {
            System.out.println("Suppression annulee.");
        }
    }
}
