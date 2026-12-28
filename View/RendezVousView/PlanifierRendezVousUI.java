package View.RendezVousView;

import java.util.Scanner;
import Controller.PlanningController;

public class PlanifierRendezVousUI {
    public void afficher(PlanningController controller, Scanner clavier) {
        try {
            System.out.println(controller.planifierRendezVous(
                    RdvSaisieUI.saisir(null, clavier)));
        } catch (Exception e) {
            System.out.println("Saisie invalide.");
        }
    }
}
