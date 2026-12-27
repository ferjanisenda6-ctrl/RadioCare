package View.ExamenView;

import java.util.Scanner;

import Controller.ExamenController;
import Entity.Examen;

public class RechercheExamenUI {
    public void afficher(ExamenController controller, Scanner clavier) {
        System.out.print("ID de l'examen : ");
        String id = clavier.nextLine();
        Examen examen = controller.rechercherExamen(id);
        if (examen == null) {
            System.out.println("Examen introuvable.");
            return;
        }
        afficherExamen(examen);
    }

    public static void afficherExamen(Examen examen) {
        System.out.println("ID : " + examen.getID_Examen());
        System.out.println("Code acte : " + examen.getCodeActe());
        System.out.println("Libelle : " + examen.getLibelle());
        System.out.println("Duree : " + examen.getDureeMinutes() + " minutes");
        System.out.println("Tarif HT : " + examen.getTarifHT());
    }
}
