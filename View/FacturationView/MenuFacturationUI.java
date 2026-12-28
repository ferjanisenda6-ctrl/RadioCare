package View.FacturationView;

import java.util.Scanner;

import Controller.FacturationController;

public class MenuFacturationUI {
    private final FacturationController controller;
    private final Scanner clavier;

    public MenuFacturationUI(FacturationController controller, Scanner clavier) {
        this.controller = controller;
        this.clavier = clavier;
    }

    public void start() {
        int choix = -1;
        while (choix != 0) {
            System.out.println("\n=================================");
            System.out.println("      MENU FACTURATION");
            System.out.println("1. Generer une facture depuis un RDV");
            System.out.println("2. Lister les factures");
            System.out.println("3. Rechercher une facture");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");

            try {
                choix = Integer.parseInt(clavier.nextLine());
            } catch (NumberFormatException e) {
                choix = -1;
            }

            if (choix == 1) {
                new GenererFactureUI().afficher(controller, clavier);
            } else if (choix == 2) {
                new ListerFacturesUI().afficher(controller);
            } else if (choix == 3) {
                new RechercheFactureUI().afficher(controller, clavier);
            } else if (choix == 0) {
                System.out.println("***quitter***");
            } else {
                System.out.println("Choix invalide.");
            }
        }
    }
}
