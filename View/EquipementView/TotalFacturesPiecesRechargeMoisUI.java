package View.EquipementView;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Controller.MaterielController;

public class TotalFacturesPiecesRechargeMoisUI {
    public void afficher(MaterielController controller, Scanner clavier) {
        System.out.println("\n--- TOTAL DES FACTURES DE PIECES DE RECHANGE ---");
        System.out.print("Entrez le mois (MM/AAAA, ex: 12/2026) : ");

        try {
            DateTimeFormatter formatMois = DateTimeFormatter.ofPattern("MM/yyyy");
            YearMonth mois = YearMonth.parse(clavier.nextLine().trim(), formatMois);
            double total = controller.totalFacturePiecesRechargeMois(mois);

            System.out.println("Total pour " + mois + " : " + total + " DT");
        } catch (DateTimeParseException e) {
            System.out.println("Erreur : format de mois invalide (utilisez MM/AAAA).");
        }
    }
}
