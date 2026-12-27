package View.EquipementView;

import java.util.Scanner;

import Controller.MaterielController;
import Entity.EquipementImagerie;

public class RechercherEquipementUI {

    public void afficher(MaterielController controller, Scanner clavier) {
        System.out.println("\n--- RECHERCHE D'UN EQUIPEMENT ---");
        System.out.print("Donner l'ID de l'equipement : ");
        String id = clavier.nextLine().trim();

        EquipementImagerie equipement = controller.rechercherEquipement(id);

        if (equipement == null) {
            System.out.println("Equipement introuvable : " + id);
        } else {
            System.out.println(equipement);
        }
    }
}
