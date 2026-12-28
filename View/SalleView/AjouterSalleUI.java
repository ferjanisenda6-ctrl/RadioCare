package View.SalleView;

import java.util.Arrays;
import java.util.Scanner;

import Controller.MaterielController;
import Entity.SalleRadiologie;
import Entity.enums.Type;

public class AjouterSalleUI {

    public void afficher(MaterielController controller, Scanner clavier) {
        try {
            System.out.println("\n--- AJOUTER UNE SALLE ---");

            System.out.print("Entrez le Nom : ");
            String nom = clavier.nextLine().trim();

            System.out.print("Entrez le Numero d'etage : ");
            int numeroEtage = Integer.parseInt(clavier.nextLine().trim());

            System.out.print("Entrez le Type de salle " + Arrays.toString(Type.values()) + " : ");
            Type typeSalle = Type.valueOf(clavier.nextLine().trim().toUpperCase());

            System.out.print("Entrez l'ID de l'equipement attribue (laisser vide si aucun) : ");
            String idEquipement = clavier.nextLine().trim();
            if (idEquipement.isEmpty()) {
                idEquipement = null;
            }

            boolean normeBlindagePlomb = lireBooleen(clavier, "Norme blindage plomb (true / false) : ");
            boolean statutDispo = lireBooleen(clavier, "Salle disponible (true / false) : ");

            // L'ID est passe a null : IdGenerator le genere dans SalleService
            SalleRadiologie salle = new SalleRadiologie(
                    null, nom, numeroEtage, typeSalle, idEquipement, normeBlindagePlomb, statutDispo);

            System.out.println(controller.ajouterSalle(salle));
        } catch (NumberFormatException e) {
            System.out.println("Erreur : le numero d'etage doit etre un entier valide.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : type de salle invalide.");
        }
    }

    private boolean lireBooleen(Scanner clavier, String message) {
        while (true) {
            System.out.print(message);
            String saisie = clavier.nextLine().trim().toLowerCase();
            if (saisie.equals("true") || saisie.equals("false")) {
                return Boolean.parseBoolean(saisie);
            }
            System.out.println("Erreur : veuillez entrer true ou false.");
        }
    }
}
