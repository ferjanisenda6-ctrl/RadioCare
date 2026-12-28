package View.MedecinView;

import java.util.Scanner;

import Controller.PersonneController;
import Entity.MedecinRadiologue;
import Entity.enums.Specialite;

public class ModifierMedecinUI {
    public void afficher(PersonneController controller, Scanner clavier) {
        try {
            System.out.println("\n--- MODIFIER UN MEDECIN ---");
            System.out.print("Entrez l'ID du medecin à modifier : ");
            String id = clavier.nextLine();
            System.out.print("Nouveau CIN : ");
            int cin = Integer.parseInt(clavier.nextLine().trim());
            System.out.print("Nouveau Nom : ");
            String nom = clavier.nextLine();
            System.out.print("Nouveau Prenom : ");
            String prenom = clavier.nextLine();
            System.out.print("Nouvelle Specialite (NEURORADIOLOGIE / OSTEO / THORACIQUE) : ");
            Specialite specialite = Specialite.valueOf(clavier.nextLine().trim().toUpperCase());
            System.out.print("Nouveau Tarif pourcentage acte : ");
            double tarif = Double.parseDouble(clavier.nextLine().trim().replace(',', '.'));
            System.out.print("Disponible dans le planning (true / false) : ");
            boolean disponible = lireBooleen(clavier);

            MedecinRadiologue medecin =
                    new MedecinRadiologue(id, cin, nom, prenom, specialite, tarif, disponible);
            System.out.println(controller.modifierMedecin(id, medecin));
        } catch (NumberFormatException e) {
            System.out.println("Erreur : CIN, tarif et pourcentage doivent etre numeriques.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : specialite invalide.");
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
            System.out.print("Erreur : veuillez entrer true ou false : ");
        }
    }
}
