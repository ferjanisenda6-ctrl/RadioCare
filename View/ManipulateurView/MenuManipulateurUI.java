package View.ManipulateurView;

import java.util.Scanner;

import Controller.PersonneController;

public class MenuManipulateurUI {
    private final PersonneController controller;
    private final Scanner clavier;

    public MenuManipulateurUI(PersonneController controller, Scanner clavier) {
        this.controller = controller;
        this.clavier = clavier;
    }

    public void start() {
        int choix = -1;
        while (choix != 0) {
            System.out.println("\n=================================");
            System.out.println("      MENU DES MANIPULATEURS");
            System.out.println("1. Ajouter un manipulateur");
            System.out.println("2. Rechercher un manipulateur");
            System.out.println("3. Lister les manipulateurs");
            System.out.println("4. Modifier un manipulateur");
            System.out.println("5. Supprimer un manipulateur");
            System.out.println("6. Calculer le salaire");
            System.out.println("0. Quitter");
            System.out.print("Donner votre choix : ");

            try {
                choix = Integer.parseInt(clavier.nextLine());
            } catch (NumberFormatException e) {
                choix = -1;
            }

            if (choix == 1) {
                new AjouterManipulateurUI().afficher(controller, clavier);
            } else if (choix == 2) {
                new RechercheManipulateurUI().afficher(controller, clavier);
            } else if (choix == 3) {
                new ListerManipulateursUI().afficher(controller);
            } else if (choix == 4) {
                new ModifierManipulateurUI().afficher(controller, clavier);
            } else if (choix == 5) {
                new SupprimerManipulateurUI().afficher(controller, clavier);
            } else if (choix == 6) {
                new CalculerSalaireUI().afficher(controller, clavier);
            } else if (choix == 0) {
                System.out.println("***quitter***");
            } else {
                System.out.println("Choix invalide, reessayez encore.");
            }
        }
    }
}
