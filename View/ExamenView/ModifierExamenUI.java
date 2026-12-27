package View.ExamenView;

import java.util.Scanner;

import Controller.ExamenController;
import Entity.Examen;
import Entity.enums.Libelle;

public class ModifierExamenUI {
    public void afficher(ExamenController controller, Scanner clavier) {
        try {
            System.out.print("ID de l'examen : ");
            String id = clavier.nextLine();

            System.out.print("Code acte : ");
            String codeActe = clavier.nextLine();

            System.out.println("Libelle disponible :");
            for (Libelle valeur : Libelle.values()) {
                System.out.println("- " + valeur);
            }
            System.out.print("Libelle : ");
            Libelle libelle = Libelle.valueOf(
                    clavier.nextLine().trim().toUpperCase());

            System.out.print("Duree estimee en minutes : ");
            int duree = Integer.parseInt(clavier.nextLine());

            System.out.print("Tarif HT : ");
            double tarif = Double.parseDouble(clavier.nextLine());

            Examen examen = new Examen(
                    id, codeActe, libelle, duree, tarif, 0.0);
            System.out.println(controller.modifierExamen(id, examen));
        } catch (NumberFormatException e) {
            System.out.println("Erreur : duree et tarif numeriques.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : libelle invalide.");
        }
    }
}
