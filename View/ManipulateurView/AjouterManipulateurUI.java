package View.ManipulateurView;

import java.util.Scanner;

import Controller.PersonneController;
import Entity.ManipulateurRadio;
import Entity.enums.Habilitations;


import java.util.ArrayList;
import java.util.List;

public class AjouterManipulateurUI {
    public void afficher(PersonneController controller, Scanner clavier) {
        try {
            System.out.println("\n--- AJOUTER UN MANIPULATEUR RADIO ---");
            // Recherche du dernier ID afin de creer un nouvel identifiant.
            List<String> ids = new ArrayList<>();
            for (ManipulateurRadio manipulateurExistant : controller.listerManipulateurs()) {
                ids.add(manipulateurExistant.getID_manip());
            }

            System.out.print("Entrez le CIN : ");
            int cin = Integer.parseInt(clavier.nextLine());
            System.out.print("Entrez le Nom : ");
            String nom = clavier.nextLine();
            System.out.print("Entrez le Prenom : ");
            String prenom = clavier.nextLine();
            System.out.print("Entrez l'Habilitation (IRM / SCANNER / RAYONS_X) : ");
            String saisieHabilitations = clavier.nextLine().trim().toUpperCase();
            List<Habilitations> habilitation = new ArrayList<>();
            for (String valeur : saisieHabilitations.split("/")) {
                String habilitationNettoyee = valeur.trim();
                if (!habilitationNettoyee.isEmpty()) {
                    habilitation.add(Habilitations.valueOf(habilitationNettoyee));
                }
            }
            System.out.print("Entrez le Tarif horaire : ");
            double tarif = Double.parseDouble(clavier.nextLine());
            System.out.print("Disponible (true / false) : ");
            boolean disponible = Boolean.parseBoolean(clavier.nextLine());
            System.out.print("Entrez le Nombre de gardes du mois : ");
            int gardes = Integer.parseInt(clavier.nextLine());

            ManipulateurRadio manipulateur = new ManipulateurRadio(
                    null, cin, nom, prenom, habilitation, tarif, disponible, gardes);
            controller.ajouterManipulateur(manipulateur);
        } catch (NumberFormatException e) {
            System.out.println("Erreur : vous devez entrer des nombres valides.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : habilitation invalide.");
        }
    }
}
