package View.EquipementView;

import java.util.Arrays;
import java.util.Scanner;

import Controller.MaterielController;
import Entity.EquipementImagerie;
import Entity.enums.StatutEquip;
import Entity.enums.Type;

public class ModifierEquipementUI {

    public void afficher(MaterielController controller, Scanner clavier) {
        System.out.println("\n--- MODIFIER UN EQUIPEMENT ---");

        try {
            System.out.print("Entrez l'ID de l'equipement a modifier : ");
            String idAModifier = clavier.nextLine().trim();

            System.out.println("--- Veuillez entrer les NOUVELLES informations ---");

            System.out.print("Nouveau Type " + Arrays.toString(Type.values()) + " : ");
            Type type = Type.valueOf(clavier.nextLine().trim().toUpperCase());

            System.out.print("Nouvelle Marque : ");
            String marque = clavier.nextLine().trim();

            System.out.print("Nouvelles Heures cumulees : ");
            double heuresCumulees = Double.parseDouble(clavier.nextLine().trim().replace(',', '.'));

            System.out.print("Nouveau Statut " + Arrays.toString(StatutEquip.values()) + " : ");
            StatutEquip statut = StatutEquip.valueOf(clavier.nextLine().trim().toUpperCase());

            System.out.print("Nouvelles Heures restantes avant maintenance : ");
            double heuresRestantes = Double.parseDouble(clavier.nextLine().trim().replace(',', '.'));

            EquipementImagerie updEquipement = new EquipementImagerie(
                    idAModifier, type, marque, heuresCumulees, statut, heuresRestantes);

            System.out.println(controller.modifierEquipement(idAModifier, updEquipement));

        } catch (NumberFormatException e) {
            System.out.println("Erreur : vous devez entrer des nombres valides.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : type ou statut invalide.");
        }
    }
}