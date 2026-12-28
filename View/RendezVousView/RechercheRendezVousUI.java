package View.RendezVousView;

import java.util.Scanner;
import Controller.PlanningController;
import Entity.RendezVous;

public class RechercheRendezVousUI {
    public void afficher(PlanningController controller, Scanner clavier) {
        System.out.print("ID RDV : ");
        RendezVous rdv =
                controller.rechercherRendezVous(clavier.nextLine());
        if (rdv != null) {
            System.out.println(rdv);
        }
    }
}
