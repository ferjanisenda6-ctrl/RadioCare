package View.CompteRenduView;

import java.util.Scanner;

import Controller.FacturationController;
import Entity.CompteRenduMedical;

public class RechercheCompteRenduUI {
    public void afficher(FacturationController controller, Scanner clavier) {
        System.out.println("\n--- RECHERCHER UN COMPTE RENDU ---");
        System.out.print("ID du compte rendu : ");
        String id = clavier.nextLine();

        CompteRenduMedical compteRendu =
                controller.rechercherCompteRendu(id);

        if (compteRendu == null) {
            return;
        }

        afficherCompteRendu(compteRendu);
    }

    public static void afficherCompteRendu(CompteRenduMedical compteRendu) {
        System.out.println("------------------------------");
        System.out.println("ID : " + compteRendu.getID_CompteRenduMedical());
        System.out.println("ID RDV : " + compteRendu.getID_RDV());
        System.out.println("Date : " + compteRendu.getDate());
        System.out.println("Ordonnance : " + compteRendu.getRefOrdonnanceTextuelle());
        System.out.println("Diagnostic : " + compteRendu.getTranscriptionDiagnosticTextuel());
        System.out.println("Code resultat : " + compteRendu.getCodeResultat());
    }
}
