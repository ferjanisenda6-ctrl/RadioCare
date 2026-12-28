
package View;

import java.util.Scanner;

import Controller.ComptabiliteController;
import Controller.ExamenController;
import Controller.FacturationController;
import Controller.MaterielController;
import Controller.PatientController;
import Controller.PersonneController;
import Controller.PlanningController;

import View.ComptabiliteView.MenuComptabiliteUI;
import View.CompteRenduView.MenuCompteRenduUI;
import View.EquipementView.MenuEquipementUI;
import View.ExamenView.MenuExamenUI;
import View.FacturationView.MenuFacturationUI;
import View.FacturationView.MenuPaiementUI;
import View.ManipulateurView.MenuManipulateurUI;
import View.MedecinView.MenuMedecinUI;
import View.PatientView.MenuPatientUI;
import View.RendezVousView.MenuPlanningUI;
import View.SalleView.MenuSalleUI;

public class MenuPrincipal {

    private final PatientController patientController;
    private final PersonneController personneController;
    private final PlanningController planningController;
    private final ExamenController examenController;
    private final FacturationController facturationController;
    private final MaterielController materielController;
    private final ComptabiliteController comptabiliteController;
    private final Scanner clavier;

    public MenuPrincipal(
            PatientController patientController,
            PersonneController personneController,
            PlanningController planningController,
            ExamenController examenController,
            FacturationController facturationController,
            MaterielController materielController,
            ComptabiliteController comptabiliteController,
            Scanner clavier) {
        this.patientController = patientController;
        this.personneController = personneController;
        this.planningController = planningController;
        this.examenController = examenController;
        this.facturationController = facturationController;
        this.materielController = materielController;
        this.comptabiliteController = comptabiliteController;
        this.clavier = clavier;
    }

    public void start() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n========================================");
            System.out.println("          RADIOCARE - MENU PRINCIPAL");
            System.out.println("========================================");
            System.out.println("1. Gestion des patients");
            System.out.println("2. Gestion des medecins");
            System.out.println("3. Gestion des manipulateurs radio");
            System.out.println("4. Gestion des rendez-vous / planning");
            System.out.println("5. Gestion des examens");
            System.out.println("6. Gestion des equipements");
            System.out.println("7. Gestion des salles");
            System.out.println("8. Gestion des comptes rendus");
            System.out.println("9. Gestion de la facturation");
            System.out.println("10. Gestion des paiements");
            System.out.println("11. Comptabilite (bilan mensuel)");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            try {
                choix = Integer.parseInt(clavier.nextLine().trim());
            } catch (NumberFormatException e) {
                choix = -1;
            }

            switch (choix) {
                case 1:
                    new MenuPatientUI(patientController, clavier).start();
                    break;
                case 2:
                    new MenuMedecinUI(personneController, clavier).start();
                    break;
                case 3:
                    new MenuManipulateurUI(personneController, clavier).start();
                    break;
                case 4:
                    new MenuPlanningUI(planningController, clavier).start();
                    break;
                case 5:
                    new MenuExamenUI(examenController, clavier).start();
                    break;
                case 6:
                    new MenuEquipementUI().afficher(materielController, clavier);
                    break;
                case 7:
                    new MenuSalleUI().afficher(materielController, clavier);
                    break;
                case 8:
                    new MenuCompteRenduUI(facturationController, clavier).start();
                    break;
                case 9:
                    new MenuFacturationUI(facturationController, clavier).start();
                    break;
                case 10:
                    new MenuPaiementUI(facturationController, clavier).start();
                    break;
                case 11:
                    new MenuComptabiliteUI().afficher(comptabiliteController, clavier);
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez entrer un chiffre entre 0 et 11.");
                    break;
            }
        }
    }
}