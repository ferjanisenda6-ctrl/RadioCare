package View.MedecinView;

import java.util.Scanner;

import Controller.PersonneController;
import Entity.MedecinRadiologue;
import Entity.enums.Specialite;

public class ModifierMedecinUI {
    public void afficher(PersonneController controller, Scanner clavier) {
        System.out.println("\n--- MODIFIER UN MEDECIN ---");
        System.out.print("Entrez l'ID du médecin à modifier : ");
        String id = clavier.nextLine();
        System.out.print("Nouveau CIN : ");
        int cin = Integer.parseInt(clavier.nextLine());
        System.out.print("Nouveau Nom : ");
        String nom = clavier.nextLine();
        System.out.print("Nouveau Prénom : ");
        String prenom = clavier.nextLine();
        System.out.print("Nouvelle Spécialité (NEURORADIOLOGIE / OSTEO / THORACIQUE) : ");
        Specialite specialite = Specialite.valueOf(clavier.nextLine().trim().toUpperCase());
        System.out.print("Nouveau Tarif pourcentage acte : ");
        double tarif = Double.parseDouble(clavier.nextLine());
        System.out.print("Disponible dans le planning (true / false) : ");
        boolean disponible = Boolean.parseBoolean(clavier.nextLine());

        MedecinRadiologue medecin = new MedecinRadiologue(id, cin, nom, prenom, specialite, tarif, disponible);
        controller.modifierMedecin(id, medecin);
    }
}
