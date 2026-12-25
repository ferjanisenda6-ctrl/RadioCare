package View.MedecinView;

import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Controller.PersonneController;

public class CalculerHonorairesUI {
    public void afficher(PersonneController controller, Scanner clavier) {
        System.out.println("--- CALCUL DES HONORAIRES DU MEDECIN ---");
        System.out.print("Donner l'ID du médecin : ");
        String id = clavier.nextLine();
        System.out.print("Donner le mois (AAAA-MM) : ");
        YearMonth mois;
        try {
            mois = YearMonth.parse(clavier.nextLine().trim());
        } catch (DateTimeParseException e) {
            System.out.println("Erreur : Format de mois incorrect (utilisez AAAA-MM).");
            return;
        }
        double montant = controller.calculerHonorairesMedecin(id, mois);
        System.out.println("Honoraires du médecin pour " + mois + " : " + montant + " DT");
    }

}
