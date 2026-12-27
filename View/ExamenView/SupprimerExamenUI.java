package View.ExamenView;

import java.util.Scanner;

import Controller.ExamenController;

public class SupprimerExamenUI {
    public void afficher(ExamenController controller, Scanner clavier) {
        System.out.print("ID de l'examen : ");
        String id = clavier.nextLine();
        System.out.print("Confirmer la suppression (oui/non) : ");
        String reponse = clavier.nextLine();

        if (reponse.equalsIgnoreCase("oui")) {
            System.out.println(controller.supprimerExamen(id));
        } else {
            System.out.println("Suppression annulee.");
        }
    }
}
