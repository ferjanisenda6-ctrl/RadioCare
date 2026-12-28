package View.EquipementView;

import java.util.Scanner;

import Controller.MaterielController;

public class SupprimerEquipementUI {

    public void afficher(MaterielController controller, Scanner clavier) {
        System.out.println("\n**** SUPPRIMER UN EQUIPEMENT ****");
        System.out.print("Donner l'ID de l'equipement a supprimer : ");
        String id = clavier.nextLine().trim();

        System.out.print("Etes-vous sur ? (oui / non) : ");
        String reponse = clavier.nextLine().trim();

        if (reponse.equalsIgnoreCase("oui")) {
            System.out.println(controller.supprimerEquipement(id));
        } else {
            System.out.println("Annulation de la suppression.");
        }
    }
}
