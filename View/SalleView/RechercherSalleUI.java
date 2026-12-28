package View.SalleView;

import java.util.Scanner;

import Controller.MaterielController;
import Entity.SalleRadiologie;

public class RechercherSalleUI {

    public void afficher(MaterielController controller, Scanner clavier) {
        System.out.println("\n--- RECHERCHE D'UNE SALLE ---");
        System.out.print("Donner l'ID de la salle : ");
        String id = clavier.nextLine().trim();

        SalleRadiologie salle = controller.rechercherSalle(id);

        if (salle == null) {
            System.out.println("Salle introuvable : " + id);
        } else {
            System.out.println(salle);
        }
    }
}