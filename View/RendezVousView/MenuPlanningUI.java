package View.RendezVousView;

import java.util.Scanner;

import Controller.PlanningController;

public class MenuPlanningUI {
    private final PlanningController controller;
    private final Scanner clavier;

    public MenuPlanningUI(PlanningController controller, Scanner clavier) {
        this.controller = controller;
        this.clavier = clavier;
    }

    public void start() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n=================================");
            System.out.println("      MENU DES RENDEZ-VOUS");
            System.out.println("=================================");
            System.out.println("1. Planifier");
            System.out.println("2. Rechercher");
            System.out.println("3. Afficher le planning");
            System.out.println("4. Modifier");
            System.out.println("5. Annuler");
            System.out.println("6. Demarrer");
            System.out.println("7. Terminer");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");

            try {
                choix = Integer.parseInt(clavier.nextLine());
            } catch (NumberFormatException e) {
                choix = -1;
            }

            if (choix == 1) {
                new PlanifierRendezVousUI().afficher(controller, clavier);
            } else if (choix == 2) {
                new RechercheRendezVousUI().afficher(controller, clavier);
            } else if (choix == 3) {
                new PlanningHebdomadaireUI().afficher(controller, clavier);
            } else if (choix == 4) {
                new ModifierRendezVousUI().afficher(controller, clavier);
            } else if (choix == 5) {
                new AnnulerRendezVousUI().afficher(controller, clavier);
            } else if (choix == 6) {
                new DemarrerRendezVousUI().afficher(controller, clavier);
            } else if (choix == 7) {
                new TerminerRendezVousUI().afficher(controller, clavier);
            } else if (choix == 0) {
                System.out.println("***quitter***");
            } else {
                System.out.println("Choix invalide.");
            }
        }
    }
}
