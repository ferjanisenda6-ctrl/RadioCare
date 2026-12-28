package View.ExamenView;

import Controller.ExamenController;

import java.util.Scanner;

public class MenuExamenUI {
    private ExamenController controller;
    private Scanner clavier;

    public MenuExamenUI(ExamenController controller) {
        this.controller = controller;
        this.clavier = new Scanner(System.in);
    }
    public MenuExamenUI(ExamenController controller, Scanner clavier) {
        this.controller = controller;
        this.clavier = clavier;
    }

    public void start() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n=================================");
            System.out.println("      MENU DES EXAMENS      ");
            System.out.println("                             ");
            System.out.println("1. Ajouter un examen");
            System.out.println("2. Rechercher un examen");
            System.out.println("3. Lister les examens");
            System.out.println("4. Modifier un examen");
            System.out.println("5. Supprimer un examen");
            System.out.println("0. Quitter");
            System.out.print("Donner votre choix : ");

            try {
                choix = Integer.parseInt(clavier.nextLine());
            } catch (NumberFormatException e) {
                choix = -1;
            }

            if (choix == 1) {
                new AjouterExamenUI().afficher(controller, clavier);
            } else if (choix == 2) {
                new RechercheExamenUI().afficher(controller, clavier);
            } else if (choix == 3) {
                new ListerExamensUI().afficher(controller);
            } else if (choix == 4) {
                new ModifierExamenUI().afficher(controller, clavier);
            } else if (choix == 5) {
                new SupprimerExamenUI().afficher(controller, clavier);
            } else if (choix == 0) {
                System.out.println("***quitter***");
            } else {
                System.out.println("Choix invalide, reessayez encore.");
            }
        }
    }
}
