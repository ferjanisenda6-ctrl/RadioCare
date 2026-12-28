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
            System.out.println("1. Gestion des examens");
            System.out.println("2. Gestion des comptes rendus");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");

            try {
                choix = Integer.parseInt(clavier.nextLine());
            } catch (NumberFormatException e) {
                choix = -1;
            }

            switch (choix) {
                case 1:
                    new MenuExamenUI(examenController).start();
                    break;
                case 2:
                    new MenuCompteRenduUI(facturationController, clavier).start();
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
