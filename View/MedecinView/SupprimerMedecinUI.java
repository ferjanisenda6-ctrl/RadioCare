package View.MedecinView;

import java.util.Scanner;

import Controller.PersonneController;

public class SupprimerMedecinUI {
    public void afficher(PersonneController controller, Scanner clavier) {
        System.out.println("****SUPPRIMER UN MEDECIN****");
        System.out.print("Donner l'ID du médecin à supprimer : ");
        String id = clavier.nextLine();
        System.out.print("Êtes-vous sûr ? (oui / non) : ");
        String reponse = clavier.nextLine();
        if (reponse.equalsIgnoreCase("oui")) {
            controller.supprimerMedecin(id);
        } else {
            System.out.println("Suppression annulée.");
        }
    }
}
