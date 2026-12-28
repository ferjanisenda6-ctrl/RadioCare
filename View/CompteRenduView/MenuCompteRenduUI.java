package View.CompteRenduView;

import java.util.Scanner;

import Controller.FacturationController;

public class MenuCompteRenduUI {
    private final FacturationController controller;
    private final Scanner clavier;

    public MenuCompteRenduUI(FacturationController controller, Scanner clavier) {
        this.controller = controller;
        this.clavier = clavier;
    }

    public void start() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n=================================");
            System.out.println("      MENU DES COMPTES RENDUS");
            System.out.println("");
            System.out.println("1. Ajouter un compte rendu");
            System.out.println("2. Rechercher un compte rendu");
            System.out.println("3. Lister les comptes rendus");
            System.out.println("4. Modifier un compte rendu");
            System.out.println("5. Supprimer un compte rendu");
            System.out.println("0. Quitter");
            System.out.print("Donner votre choix : ");

            try {
                choix = Integer.parseInt(clavier.nextLine());
            } catch (NumberFormatException e) {
                choix = -1;
            }

            if (choix == 1) {
                new AjouterCompteRenduUI().afficher(controller, clavier);
            } else if (choix == 2) {
                new RechercheCompteRenduUI().afficher(controller, clavier);
            } else if (choix == 3) {
                new ListerComptesRendusUI().afficher(controller);
            } else if (choix == 4) {
                new ModifierCompteRenduUI().afficher(controller, clavier);
            } else if (choix == 5) {
                new SupprimerCompteRenduUI().afficher(controller, clavier);
            } else if (choix == 0) {
                System.out.println("***quitter***");
            } else {
                System.out.println("Choix invalide, reessayez encore.");
            }
        }
    }
}
