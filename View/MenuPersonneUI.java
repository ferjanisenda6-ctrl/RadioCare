package View;

import java.util.Scanner;

import Controller.PersonneController;
import View.MedecinView.*;
import View.ManipulateurView.*;

public class MenuPersonneUI {
    private final PersonneController controller;
    private final Scanner clavier;

    public MenuPersonneUI(PersonneController controller) {
        this.controller = controller;
        this.clavier = new Scanner(System.in);
    }

    public void start() {
        int choix = -1;
        while (choix != 0) {
            System.out.println("\n=================================");
            System.out.println("      MENU DU PERSONNEL");
            System.out.println("1. Ajouter un médecin");
            System.out.println("2. Modifier un médecin");
            System.out.println("3. Supprimer un médecin");
            System.out.println("4. Rechercher un médecin");
            System.out.println("5. Lister les médecins");
            System.out.println("6. Ajouter un manipulateur radio");
            System.out.println("7. Modifier un manipulateur radio");
            System.out.println("8. Supprimer un manipulateur radio");
            System.out.println("9. Rechercher un manipulateur radio");
            System.out.println("10. Lister les manipulateurs radio");
            System.out.println("11. Calculer les honoraires d'un médecin");
            System.out.println("12. Calculer le salaire d'un manipulateur");
            System.out.println("0. Quitter");
            System.out.print("Donner votre choix : ");

            String texteSaisi = clavier.nextLine();
            try {
                choix = Integer.parseInt(texteSaisi);
            } catch (NumberFormatException e) {
                choix = -1;
            }

            if (choix == 1) {
                AjouterMedecinUI ui = new AjouterMedecinUI();
                ui.afficher(controller, clavier);
            }
            if (choix == 2) {
                ModifierMedecinUI ui = new ModifierMedecinUI();
                ui.afficher(controller, clavier);
            }
            if (choix == 3) {
                SupprimerMedecinUI ui = new SupprimerMedecinUI();
                ui.afficher(controller, clavier);
            }
            if (choix == 4) {
                RechercheMedecinUI ui = new RechercheMedecinUI();
                ui.afficher(controller, clavier);
            }
            if (choix == 5) {
                ListerMedecinsUI ui = new ListerMedecinsUI();
                ui.afficher(controller);
            }
            if (choix == 6) {
                AjouterManipulateurUI ui = new AjouterManipulateurUI();
                ui.afficher(controller, clavier);
            }
            if (choix == 7) {
                ModifierManipulateurUI ui = new ModifierManipulateurUI();
                ui.afficher(controller, clavier);
            }
            if (choix == 8) {
                SupprimerManipulateurUI ui = new SupprimerManipulateurUI();
                ui.afficher(controller, clavier);
            }
            if (choix == 9) {
                RechercheManipulateurUI ui = new RechercheManipulateurUI();
                ui.afficher(controller, clavier);
            }
            if (choix == 10) {
                ListerManipulateursUI ui = new ListerManipulateursUI();
                ui.afficher(controller);
            }
            if (choix == 11) {
                CalculerHonorairesUI ui = new CalculerHonorairesUI();
                ui.afficher(controller, clavier);
            }
            if (choix == 12) {
                CalculerSalaireUI ui = new CalculerSalaireUI();
                ui.afficher(controller, clavier);
            }
            if (choix == 0) {
                System.out.println("*** quitter ***");
            } else if (choix < 1 || choix > 12) {
                System.out.println("choix invalide, réessayez encore.");
            }
        }
    }
}
