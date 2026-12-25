package View.ManipulateurView;

import java.util.List;

import Controller.PersonneController;
import Entity.ManipulateurRadio;

public class ListerManipulateursUI {
    public void afficher(PersonneController controller) {
        List<ManipulateurRadio> manipulateurs = controller.listerManipulateurs();
        System.out.println("****LISTE DE TOUS LES MANIPULATEURS RADIO****");
        if (manipulateurs.isEmpty()) {
            System.out.println("Aucun manipulateur enregistré.");
            return;
        }
        for (ManipulateurRadio manipulateur : manipulateurs) {
            RechercheManipulateurUI.afficherManipulateur(manipulateur);
        }
    }
}
