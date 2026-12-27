package View.ExamenView;

import java.util.List;

import Controller.ExamenController;
import Entity.Examen;

public class ListerExamensUI {
    public void afficher(ExamenController controller) {
        List<Examen> examens = controller.listerExamens();
        if (examens.isEmpty()) {
            System.out.println("Aucun examen enregistre.");
            return;
        }
        for (Examen examen : examens) {
            RechercheExamenUI.afficherExamen(examen);
            System.out.println("------------------------------");
        }
    }
}
