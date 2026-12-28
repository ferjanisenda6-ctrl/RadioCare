package View.RendezVousView;

import java.util.Scanner;
import Controller.PlanningController;

public class DemarrerRendezVousUI {
    public void afficher(PlanningController controller, Scanner clavier) {
        System.out.print("ID RDV : ");
        System.out.println(controller.demarrerRendezVous(clavier.nextLine()));
    }
}
