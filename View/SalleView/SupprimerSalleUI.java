package View.SalleView;

import java.util.Scanner;

import Controller.MaterielController;

public class SupprimerSalleUI {

    public void afficher(MaterielController controller, Scanner clavier) {
        System.out.println("\n**** SUPPRIMER UNE SALLE ****");
        System.out.print("Donner l'ID de la salle a supprimer : ");
        String id = clavier.nextLine().trim();

        System.out.print("Etes-vous sur ? (oui / non) : ");
        String reponse = clavier.nextLine().trim();

        if (reponse.equalsIgnoreCase("oui")) {
            System.out.println(controller.supprimerSalle(id));
        } else {
            System.out.println("Annulation de la suppression.");
        }
    }
}
