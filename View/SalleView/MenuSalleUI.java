package View.SalleView;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Controller.MaterielController;
import Entity.SalleRadiologie;

public class MenuSalleUI {

    public void afficher(MaterielController controller, Scanner clavier) {
        int choix = -1;

        do {
            System.out.println("\n===== GESTION DES SALLES =====");
            System.out.println("1. Ajouter une salle");
            System.out.println("2. Modifier une salle");
            System.out.println("3. Supprimer une salle");
            System.out.println("4. Rechercher une salle");
            System.out.println("5. Lister toutes les salles");
            System.out.println("6. Verifier la disponibilite d'une salle");
            System.out.println("7. Verifier la conformite d'une salle");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            try {
                choix = Integer.parseInt(clavier.nextLine().trim());
            } catch (NumberFormatException e) {
                choix = -1;
            }

            switch (choix) {
                case 1:
                    new AjouterSalleUI().afficher(controller, clavier);
                    break;
                case 2:
                    new ModifierSalleUI().afficher(controller, clavier);
                    break;
                case 3:
                    new SupprimerSalleUI().afficher(controller, clavier);
                    break;
                case 4:
                    new RechercherSalleUI().afficher(controller, clavier);
                    break;
                case 5:
                    new ListerSallesUI().afficher(controller);
                    break;
                case 6:
                    verifierDisponibilite(controller, clavier);
                    break;
                case 7:
                    verifierConformite(controller, clavier);
                    break;
                case 0:
                    System.out.println("Retour au menu principal...");
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez entrer un chiffre entre 0 et 7.");
                    break;
            }
        } while (choix != 0);
    }

    private void verifierDisponibilite(MaterielController controller, Scanner clavier) {
        System.out.println("\n--- VERIFIER LA DISPONIBILITE D'UNE SALLE ---");
        try {
            System.out.print("Entrez l'ID de la salle : ");
            String id = clavier.nextLine().trim();

            if (controller.rechercherSalle(id) == null) {
                System.out.println("Salle introuvable : " + id);
                return;
            }

            System.out.print("Entrez la date (JJ/MM/AAAA) : ");
            DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate date = LocalDate.parse(clavier.nextLine().trim(), formatDate);

            System.out.print("Entrez l'heure de debut (HH:mm) : ");
            LocalTime debut = LocalTime.parse(clavier.nextLine().trim());

            System.out.print("Entrez la duree en minutes : ");
            int dureeMinutes = Integer.parseInt(clavier.nextLine().trim());

            if (dureeMinutes <= 0) {
                System.out.println("Erreur : la duree doit etre strictement positive.");
                return;
            }

            boolean disponible = controller.verifierDisponibiliteSalle(id, date, debut, dureeMinutes);
            if (disponible) {
                System.out.println("La salle " + id + " est disponible sur ce creneau.");
            } else {
                System.out.println("La salle " + id + " n'est pas disponible sur ce creneau.");
            }
        } catch (DateTimeParseException e) {
            System.out.println("Erreur : format de date (JJ/MM/AAAA) ou d'heure (HH:mm) invalide.");
        } catch (NumberFormatException e) {
            System.out.println("Erreur : la duree doit etre un entier valide.");
        }
    }

    private void verifierConformite(MaterielController controller, Scanner clavier) {
        System.out.println("\n--- VERIFIER LA CONFORMITE D'UNE SALLE ---");
        System.out.print("Entrez l'ID de la salle : ");
        String id = clavier.nextLine().trim();

        SalleRadiologie salle = controller.rechercherSalle(id);
        if (salle == null) {
            System.out.println("Salle introuvable : " + id);
            return;
        }

        boolean conforme = controller.verifierConformiteSalle(salle);
        if (conforme) {
            System.out.println("La salle " + id + " est conforme (blindage plomb et equipement EN_SERVICE).");
        } else {
            System.out.println("La salle " + id + " n'est pas conforme.");
        }
    }
}
