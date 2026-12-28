package View.RendezVousView;

import java.time.LocalDate;
import java.util.Scanner;
import Controller.PlanningController;

public class PlanningHebdomadaireUI {
    public void afficher(PlanningController controller, Scanner clavier) {
        try {
            System.out.print("Date du lundi (AAAA-MM-JJ) : ");
            LocalDate lundi = LocalDate.parse(clavier.nextLine());
            controller.afficherPlanningHebdomadaire(lundi);
        } catch (Exception e) {
            System.out.println("Date invalide.");
        }
    }
}
