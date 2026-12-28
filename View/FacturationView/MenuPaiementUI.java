package View.FacturationView;

import java.util.Scanner;

import Controller.FacturationController;

public class MenuPaiementUI {
    private final FacturationController controller;
    private final Scanner clavier;

    public MenuPaiementUI(FacturationController controller, Scanner clavier) {
        this.controller = controller;
        this.clavier = clavier;
    }

    public void start() {
        int choix = -1;
        while (choix != 0) {
            System.out.println("\n=================================");
            System.out.println("      MENU DES PAIEMENTS");
            System.out.println("1. Enregistrer un paiement");
            System.out.println("2. Rechercher un paiement");
            System.out.println("3. Lister les paiements");
            System.out.println("4. Modifier un paiement");
            System.out.println("5. Supprimer un paiement");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");

            try {
                choix = Integer.parseInt(clavier.nextLine());
            } catch (NumberFormatException e) {
                choix = -1;
            }

            if (choix == 1) {
                new EnregistrerPaiementUI().afficher(controller, clavier);
            } else if (choix == 2) {
                new RecherchePaiementUI().afficher(controller, clavier);
            } else if (choix == 3) {
                new ListerPaiementsUI().afficher(controller);
            } else if (choix == 4) {
                new ModifierPaiementUI().afficher(controller, clavier);
            } else if (choix == 5) {
                new SupprimerPaiementUI().afficher(controller, clavier);
            } else if (choix == 0) {
                System.out.println("***quitter***");
            } else {
                System.out.println("Choix invalide.");
            }
        }
    }
}
