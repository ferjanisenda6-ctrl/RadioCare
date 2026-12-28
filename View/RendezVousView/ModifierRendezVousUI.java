package View.RendezVousView;

import java.util.Scanner;
import Controller.PlanningController;

public class ModifierRendezVousUI {
    public void afficher(PlanningController controller, Scanner clavier) {
        try {
            System.out.print("ID RDV : ");
            String id = clavier.nextLine();
            System.out.println(controller.modifierRendezVous(
                    RdvSaisieUI.saisir(id, clavier)));
        } catch (Exception e) {
            System.out.println("Saisie invalide.");
        }
    }
}
