package View.ManipulateurView;

import java.util.Scanner;

import Controller.PersonneController;
import Entity.ManipulateurRadio;
import Entity.enums.Habilitations;

public class ModifierManipulateurUI {
    public void afficher(PersonneController controller, Scanner clavier) {
        System.out.println("\n--- MODIFIER UN MANIPULATEUR RADIO ---");
        System.out.print("Entrez l'ID du manipulateur à modifier : ");
        String id = clavier.nextLine();
        System.out.print("Nouveau CIN : ");
        int cin = Integer.parseInt(clavier.nextLine());
        System.out.print("Nouveau Nom : ");
        String nom = clavier.nextLine();
        System.out.print("Nouveau Prénom : ");
        String prenom = clavier.nextLine();
        System.out.print("Nouvelle Habilitation (IRM / SCANNER / RAYONS_X) : ");
        Habilitations habilitation = Habilitations.valueOf(clavier.nextLine().trim().toUpperCase());
        System.out.print("Nouveau Tarif horaire : ");
        double tarif = Double.parseDouble(clavier.nextLine());
        System.out.print("Disponible (true / false) : ");
        boolean disponible = Boolean.parseBoolean(clavier.nextLine());
        System.out.print("Nouveau Nombre de gardes du mois : ");
        int gardes = Integer.parseInt(clavier.nextLine());

        ManipulateurRadio manipulateur = new ManipulateurRadio(
                id, cin, nom, prenom, habilitation, tarif, disponible, gardes);
        controller.modifierManipulateur(id, manipulateur);
    }
}
