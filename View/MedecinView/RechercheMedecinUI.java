package View.MedecinView;

import java.util.Scanner;

import Controller.PersonneController;
import Entity.MedecinRadiologue;

public class RechercheMedecinUI {
    public void afficher(PersonneController controller, Scanner clavier) {
        System.out.println("--- La recherche du medecin ---");
        System.out.print("Donner l'ID du medecin : ");
        String id = clavier.nextLine();
        MedecinRadiologue medecin = controller.rechercherMedecin(id);
        if (medecin == null) {
            return;
        }
        afficherMedecin(medecin);
    }

    static void afficherMedecin(MedecinRadiologue medecin) {
        System.out.println("------------------------------");
        System.out.println("ID : " + medecin.getID_Medecin());
        System.out.println("CIN : " + medecin.getCIN());
        System.out.println("Nom : " + medecin.getNom() + " " + medecin.getPrenom());
        System.out.println("Specialite : " + medecin.getSpecialite());
        System.out.println("Tarif pourcentage : " + medecin.getTarifPourcentageActe());
        System.out.println("Disponible : " + (medecin.isDispoPlanning() ? "Oui" : "Non"));
    }
}
