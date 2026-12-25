package View.ManipulateurView;

import java.util.Scanner;

import Controller.PersonneController;

public class SupprimerManipulateurUI {
    public void afficher(PersonneController controller, Scanner clavier) {
        System.out.println("****SUPPRIMER UN MANIPULATEUR RADIO****");
        System.out.print("Donner l'ID du manipulateur à supprimer : ");
        String id = clavier.nextLine();
        System.out.print("Êtes-vous sûr ? (oui / non) : ");
        String reponse = clavier.nextLine();
        if (reponse.equalsIgnoreCase("oui")) {
            controller.supprimerManipulateur(id);
        } else {
            System.out.println("Suppression annulée.");
        }
    }
}
