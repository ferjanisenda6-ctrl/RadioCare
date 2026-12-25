package View.ManipulateurView;

import java.util.Scanner;

import Controller.PersonneController;
import Entity.ManipulateurRadio;

public class RechercheManipulateurUI {
    public void afficher(PersonneController controller, Scanner clavier) {
        System.out.println("--- La recherche du manipulateur radio ---");
        System.out.print("Donner l'ID du manipulateur : ");
        String id = clavier.nextLine();
        ManipulateurRadio manipulateur = controller.rechercherManipulateur(id);
        if (manipulateur == null) {
            return;
        }
        afficherManipulateur(manipulateur);
    }

    static void afficherManipulateur(ManipulateurRadio manipulateur) {
        System.out.println("------------------------------");
        System.out.println("ID : " + manipulateur.getID_manip());
        System.out.println("CIN : " + manipulateur.getCIN());
        System.out.println("Nom : " + manipulateur.getNom() + " " + manipulateur.getPrenom());
        System.out.println("Habilitation : " + manipulateur.getHabilitations());
        System.out.println("Tarif horaire : " + manipulateur.getTarifHoraire() + " DT");
        System.out.println("Disponible : " + (manipulateur.isStatutDispo() ? "Oui" : "Non"));
        System.out.println("Gardes du mois : " + manipulateur.getNbGardesMois());
    }
}
