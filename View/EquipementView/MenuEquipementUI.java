package View.EquipementView;

import java.util.List;
import java.util.Scanner;

import Controller.MaterielController;
import Entity.EquipementImagerie;

public class MenuEquipementUI {

    public void afficher(MaterielController controller, Scanner clavier) {
        int choix = -1;

        do {
            System.out.println("\n===== GESTION DES EQUIPEMENTS =====");
            System.out.println("1. Ajouter un equipement");
            System.out.println("2. Modifier un equipement");
            System.out.println("3. Supprimer un equipement");
            System.out.println("4. Rechercher un equipement");
            System.out.println("5. Lister tous les equipements");
            System.out.println("6. Effectuer une maintenance");
            System.out.println("7. Declarer une panne");
            System.out.println("8. Voir les alertes de maintenance");
            System.out.println("9. Voir le rapport d'usure");
            System.out.println("10. Ajouter un justificatif");
            System.out.println("11. Lister les justificatifs d'un equipement");
            System.out.println("12. Voir le total des factures de pieces du mois");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            try {
                choix = Integer.parseInt(clavier.nextLine().trim());
            } catch (NumberFormatException e) {
                choix = -1;
            }

            switch (choix) {
                case 1:
                    new AjouterEquipementUI().afficher(controller, clavier);
                    break;
                case 2:
                    new ModifierEquipementUI().afficher(controller, clavier);
                    break;
                case 3:
                    new SupprimerEquipementUI().afficher(controller, clavier);
                    break;
                case 4:
                    new RechercherEquipementUI().afficher(controller,clavier);
                    break;
                case 5:
                    new ListerEquipementsUI().afficher(controller);
                    break;
                case 6:
                    gererMaintenance(controller, clavier);
                    break;
                case 7:
                    gererPanne(controller, clavier);
                    break;
                case 8:
                    afficherAlertes(controller);
                    break;
                case 9:
                    afficherRapportUsure(controller);
                    break;
                case 10:
                    new AjouterJustificatifUI().afficher(controller, clavier);
                    break;
                case 11:
                    new ListerJustificatifsEquipementUI().afficher(controller, clavier);
                    break;
                case 12:
                    new TotalFacturesPiecesRechargeMoisUI().afficher(controller, clavier);
                    break;
                case 0:
                    System.out.println("Retour au menu principal...");
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez entrer un chiffre entre 0 et 12.");
                    break;
            }
        } while (choix != 0);
    }

    private void gererMaintenance(MaterielController controller, Scanner clavier) {
        System.out.println("\n--- EFFECTUER UNE MAINTENANCE ---");
        System.out.print("Entrez l'ID de l'equipement : ");
        String id = clavier.nextLine().trim();

        System.out.print("Entrez le nouveau quota d'heures : ");
        try {
            double quota = Double.parseDouble(clavier.nextLine().trim().replace(',', '.'));
            System.out.println(controller.effectuerMaintenance(id, quota));
        } catch (NumberFormatException e) {
            System.out.println("Erreur : veuillez entrer un nombre valide pour le quota.");
        }
    }

    private void gererPanne(MaterielController controller, Scanner clavier) {
        System.out.println("\n--- DECLARER UNE PANNE ---");
        System.out.print("Entrez l'ID de l'equipement : ");
        String id = clavier.nextLine().trim();

        System.out.println(controller.declarerPanne(id));
    }

    private void afficherAlertes(MaterielController controller) {
        System.out.println("\n--- ALERTES DE MAINTENANCE ---");
        List<EquipementImagerie> alertes = controller.getAlertesMaintenance();

        if (alertes == null || alertes.isEmpty()) {
            System.out.println("Aucune alerte de maintenance.");
            return;
        }

        for (EquipementImagerie equipement : alertes) {
            System.out.println(equipement);
        }
    }

    private void afficherRapportUsure(MaterielController controller) {
        System.out.println("\n--- RAPPORT D'USURE ---");
        List<String> rapport = controller.getRapportUsure();

        if (rapport == null || rapport.isEmpty()) {
            System.out.println("Aucune donnee d'usure disponible.");
            return;
        }

        for (String ligne : rapport) {
            System.out.println(ligne);
        }
    }
}
