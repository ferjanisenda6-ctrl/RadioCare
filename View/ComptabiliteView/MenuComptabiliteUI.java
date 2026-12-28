package View.ComptabiliteView;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Controller.ComptabiliteController;

public class MenuComptabiliteUI {

    public void afficher(ComptabiliteController controller, Scanner clavier) {
        int choix = -1;

        do {
            System.out.println("\n===== GESTION DE LA COMPTABILITE =====");
            System.out.println("1. Afficher le bilan mensuel");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            try {
                choix = Integer.parseInt(clavier.nextLine().trim());
            } catch (NumberFormatException e) {
                choix = -1;
            }

            switch (choix) {
                case 1:
                    afficherBilanMensuel(controller, clavier);
                    break;
                case 0:
                    System.out.println("Retour au menu principal...");
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez entrer 0 ou 1.");
                    break;
            }
        } while (choix != 0);
    }

    private void afficherBilanMensuel(ComptabiliteController controller, Scanner clavier) {
        System.out.println("\n--- BILAN MENSUEL ---");
        System.out.print("Entrez le mois (MM/AAAA, ex: 12/2026) : ");

        try {
            DateTimeFormatter formatMois = DateTimeFormatter.ofPattern("MM/yyyy");
            YearMonth mois = YearMonth.parse(clavier.nextLine().trim(), formatMois);

            System.out.println(controller.bilanMensuel(mois));
        } catch (DateTimeParseException e) {
            System.out.println("Erreur : format de mois invalide (utilisez MM/AAAA).");
        }
    }
}
