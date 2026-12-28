package View.EquipementView;

import java.util.List;

import Controller.MaterielController;
import Entity.EquipementImagerie;

public class ListerEquipementsUI {

    public void afficher(MaterielController controller) {
        System.out.println("\n**** LISTE DE TOUS LES EQUIPEMENTS ****");
        List<EquipementImagerie> equipements = controller.listerEquipements();

        if (equipements == null || equipements.isEmpty()) {
            System.out.println("Aucun equipement enregistre.");
            return;
        }

        for (EquipementImagerie equipement : equipements) {
            System.out.println(equipement);//elle va eppeler directement la fonction toString pour afficher tous les donnes de l'equipements
        }
    }
}
