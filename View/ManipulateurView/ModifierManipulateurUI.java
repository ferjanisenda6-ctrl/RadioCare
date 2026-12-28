package View.ManipulateurView;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Controller.PersonneController;
import Entity.ManipulateurRadio;
import Entity.enums.Habilitations;

public class ModifierManipulateurUI {
    public void afficher(PersonneController controller, Scanner clavier) {
        try {
            System.out.println("\n--- MODIFIER UN MANIPULATEUR RADIO ---");
            System.out.print("Entrez l'ID du manipulateur à modifier : ");
            String id = clavier.nextLine();
            System.out.print("Nouveau CIN : ");
            int cin = Integer.parseInt(clavier.nextLine().trim());
            System.out.print("Nouveau Nom : ");
            String nom = clavier.nextLine();
            System.out.print("Nouveau Prenom : ");
            String prenom = clavier.nextLine();
            System.out.print("Nouvelles Habilitations (IRM / SCANNER / RAYONS_X) : ");
            String saisieHabilitations = clavier.nextLine().trim().toUpperCase();
            List<Habilitations> habilitation = new ArrayList<>();
            for (String valeur : saisieHabilitations.split("/")) {
                String habilitationNettoyee = valeur.trim();
                if (!habilitationNettoyee.isEmpty()) {
                    habilitation.add(Habilitations.valueOf(habilitationNettoyee));
                }
            }
            if (habilitation.isEmpty()) {
                System.out.println("Erreur : au moins une habilitation est requise.");
                return;
            }
            System.out.print("Nouveau Tarif horaire : ");
            double tarif = Double.parseDouble(clavier.nextLine().trim().replace(',', '.'));
            System.out.print("Disponible (true / false) : ");
            boolean disponible = lireBooleen(clavier);
            System.out.print("Nouveau Nombre de gardes du mois : ");
            int gardes = Integer.parseInt(clavier.nextLine().trim());

            ManipulateurRadio manipulateur = new ManipulateurRadio(
                    id, cin, nom, prenom, habilitation, tarif, disponible, gardes);
            System.out.println(controller.modifierManipulateur(id, manipulateur));
        } catch (NumberFormatException e) {
            System.out.println("Erreur : CIN, tarif et nombre de gardes doivent etre numeriques.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : habilitation invalide.");
        }
    }

    private boolean lireBooleen(Scanner clavier) {
        while (true) {
            String saisie = clavier.nextLine().trim();
            if (saisie.equalsIgnoreCase("true")) {
                return true;
            }
            if (saisie.equalsIgnoreCase("false")) {
                return false;
            }
            System.out.print("Erreur : veuillez entrer true / false : ");
        }
    }
}
