package View.SalleView;

import java.util.List;

import Controller.MaterielController;
import Entity.SalleRadiologie;

public class ListerSallesUI {

    public void afficher(MaterielController controller) {
        System.out.println("\n**** LISTE DE TOUTES LES SALLES ****");
        List<SalleRadiologie> salles = controller.listerSalles();

        if (salles == null || salles.isEmpty()) {
            System.out.println("Aucune salle enregistree.");
            return;
        }

        for (SalleRadiologie salle : salles) {
            System.out.println(salle);
        }
    }
}