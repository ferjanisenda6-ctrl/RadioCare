package View.EquipementView;

import java.util.Arrays;
import java.util.Scanner;

import Controller.MaterielController;
import Entity.EquipementImagerie;
import Entity.enums.StatutEquip;
import Entity.enums.Type;

public class AjouterEquipementUI {
    public void afficher(MaterielController controller, Scanner clavier) {
        try {
            System.out.println("\n--- AJOUTER UN EQUIPEMENT ---");

            System.out.print("Entrez le Type " + Arrays.toString(Type.values()) + " : ");
            Type type = Type.valueOf(clavier.nextLine().trim().toUpperCase());

            System.out.print("Entrez la Marque : ");
            String marque = clavier.nextLine().trim();

            System.out.print("Entrez les Heures cumulees : ");
            double heuresCumulees = Double.parseDouble(clavier.nextLine().trim().replace(',', '.'));

            System.out.print("Entrez le Statut " + Arrays.toString(StatutEquip.values()) + " : ");
            StatutEquip statut = StatutEquip.valueOf(clavier.nextLine().trim().toUpperCase());

            System.out.print("Entrez les Heures restantes avant maintenance : ");
            double heuresRestantes = Double.parseDouble(clavier.nextLine().trim().replace(',', '.'));

            EquipementImagerie equipement = new EquipementImagerie(
                    null, type, marque, heuresCumulees, statut, heuresRestantes);

            System.out.println(controller.ajouterEquipement(equipement));
        } catch (NumberFormatException e) {
            System.out.println("Erreur : vous devez entrer des nombres valides.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : type ou statut invalide.");
        }
    }
}
