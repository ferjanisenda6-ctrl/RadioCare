package View.ManipulateurView;

import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Controller.PersonneController;

public class CalculerSalaireUI {
    public void afficher(PersonneController controller, Scanner clavier) {
        System.out.println("--- CALCUL DU SALAIRE DU MANIPULATEUR ---");
        System.out.print("Donner l'ID du manipulateur : ");
        String id = clavier.nextLine();
        System.out.print("Donner le mois (AAAA-MM) : ");
        YearMonth mois;
        try {
            mois = YearMonth.parse(clavier.nextLine().trim());
        } catch (DateTimeParseException e) {
            System.out.println("Erreur : Format de mois incorrect (utilisez AAAA-MM).");
            return;
        }
        double montant = controller.calculerSalaireManipulateur(id, mois);
        System.out.println("Salaire du manipulateur pour " + mois + " : " + montant + " DT");
    }

}
