package View.MedecinView;

import java.util.Scanner;

import Controller.PersonneController;

public class MenuMedecinUI {
    private final PersonneController controller;
    private final Scanner clavier;

    public MenuMedecinUI(PersonneController controller, Scanner clavier) {
        this.controller = controller;
        this.clavier = clavier;
    }

    public void start() {
        int choix = -1;
        while (choix != 0) {
            System.out.println("\n=================================");
            System.out.println("      MENU DES MEDECINS");
            System.out.println("1. Ajouter un medecin");
            System.out.println("2. Rechercher un medecin");
            System.out.println("3. Lister les medecins");
            System.out.println("4. Modifier un medecin");
            System.out.println("5. Supprimer un medecin");
            System.out.println("6. Calculer les honoraires");
            System.out.println("0. Quitter");
            System.out.print("Donner votre choix : ");

            try {
                choix = Integer.parseInt(clavier.nextLine());
            } catch (NumberFormatException e) {
                choix = -1;
            }

            if (choix == 1) {
                new AjouterMedecinUI().afficher(controller, clavier);
            } else if (choix == 2) {
                new RechercheMedecinUI().afficher(controller, clavier);
            } else if (choix == 3) {
                new ListerMedecinsUI().afficher(controller);
            } else if (choix == 4) {
                new ModifierMedecinUI().afficher(controller, clavier);
            } else if (choix == 5) {
                new SupprimerMedecinUI().afficher(controller, clavier);
            } else if (choix == 6) {
                new CalculerHonorairesUI().afficher(controller, clavier);
            } else if (choix == 0) {
                System.out.println("***quitter***");
            } else {
                System.out.println("Choix invalide, reessayez encore.");
            }
        }
    }
}
