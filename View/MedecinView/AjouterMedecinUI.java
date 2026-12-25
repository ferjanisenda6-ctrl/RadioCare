package View.MedecinView;

import java.util.Scanner;

import Controller.PersonneController;
import Entity.MedecinRadiologue;
import Entity.enums.Specialite;
import View.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class AjouterMedecinUI {
    public void afficher(PersonneController controller, Scanner clavier) {
        try {
            System.out.println("\n--- AJOUTER UN MEDECIN ---");
            // On récupere tous les identifiants pour ne pas reprendre un numero deja utilisé.
            List<String> ids = new ArrayList<>();
            for (MedecinRadiologue medecinExistant : controller.listerMedecins()) {
                ids.add(medecinExistant.getID_Medecin());
            }
            IdGenerator<MedecinRadiologue> idGenerator =
                    new IdGenerator<>(MedecinRadiologue.class);
            String id = idGenerator.generateId(ids);

            System.out.print("Entrez le CIN : ");
            int cin = Integer.parseInt(clavier.nextLine());
            System.out.print("Entrez le Nom : ");
            String nom = clavier.nextLine();
            System.out.print("Entrez le Prénom : ");
            String prenom = clavier.nextLine();
            System.out.print("Entrez la Spécialité (NEURORADIOLOGIE / OSTEO / THORACIQUE) : ");
            Specialite specialite = Specialite.valueOf(clavier.nextLine().trim().toUpperCase());
            System.out.print("Entrez le Tarif pourcentage acte : ");
            double tarif = Double.parseDouble(clavier.nextLine());
            System.out.print("Disponible dans le planning (true / false) : ");
            boolean disponible = Boolean.parseBoolean(clavier.nextLine());

            MedecinRadiologue medecin =
                    new MedecinRadiologue(id, cin, nom, prenom, specialite, tarif, disponible);
            controller.ajouterMedecin(medecin);
        } catch (NumberFormatException e) {
            System.out.println("Erreur : vous devez entrer des nombres valides.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : spécialité invalide.");
        }
    }
}
