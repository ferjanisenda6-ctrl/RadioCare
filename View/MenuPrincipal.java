package View;

import Controller.ComptabiliteController;
import Controller.ExamenController;
import Controller.FacturationController;
import Controller.MaterielController;
import Controller.PatientController;
import Controller.PersonneController;
import Controller.PlanningController;
import View.ExamenView.MenuExamenUI;
import View.CompteRenduView.MenuCompteRenduUI;
import View.PatientView.MenuPatientUI;
import View.MedecinView.MenuMedecinUI;
import View.ManipulateurView.MenuManipulateurUI;
import View.EquipementView.MenuEquipementUI;
import View.SalleView.MenuSalleUI;
import View.RendezVousView.MenuPlanningUI;
import View.FacturationView.MenuFacturationUI;
import View.ComptabiliteView.MenuComptabiliteUI;
import View.FacturationView.MenuPaiementUI;

import java.util.Scanner;

public class MenuPrincipal {
    private final PatientController patientController;
    private final PersonneController personneController;
    private final MaterielController materielController;
    private final PlanningController planningController;
    private final ExamenController examenController;
    private final ComptabiliteController comptabiliteController;
    private final FacturationController facturationController;

    public MenuPrincipal(PatientController patientController,
            PersonneController personneController,
            MaterielController materielController,
            PlanningController planningController,
            ExamenController examenController,
            ComptabiliteController comptabiliteController,
            FacturationController facturationController) {
        this.patientController = patientController;
        this.personneController = personneController;
        this.materielController = materielController;
        this.planningController = planningController;
        this.examenController = examenController;
        this.comptabiliteController = comptabiliteController;
        this.facturationController = facturationController;
    }

    public void afficherMenu() {
        Scanner clavier = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n===== RADIOCARE =====");
            System.out.println("1. Gestion des patients");
            System.out.println("2. Gestion des medecins");
            System.out.println("3. Gestion des manipulateurs");
            System.out.println("4. Gestion des examens");
            System.out.println("5. Gestion des equipements");
            System.out.println("6. Gestion des salles");
            System.out.println("7. Gestion des rendez-vous");
            System.out.println("8. Gestion des factures");
            System.out.println("9. Gestion des paiements");
            System.out.println("10. Gestion des comptes rendus");
            System.out.println("11. Comptabilite");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");

            try {
                choix = Integer.parseInt(clavier.nextLine());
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
                    new MenuExamenUI(examenController, clavier).start();
                    break;
                case 5:
                    new MenuEquipementUI(materielController, clavier).start();
                    break;
                case 6:
                    new MenuSalleUI(materielController, clavier).start();
                    break;
                case 7:
                    new MenuPlanningUI(planningController, clavier).start();
                    break;
                case 8:
                    new MenuFacturationUI(facturationController, clavier).start();
                    break;
                case 9:
                    new MenuPaiementUI(facturationController, clavier).start();
                    break;
                case 10:
                    new MenuCompteRenduUI(facturationController, clavier).start();
                    break;
                case 11:
                    new MenuComptabiliteUI(comptabiliteController, clavier).start();
                    break;
                case 0:
                    System.out.println("Au revoir.");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        } while (choix != 0);
    }
}
