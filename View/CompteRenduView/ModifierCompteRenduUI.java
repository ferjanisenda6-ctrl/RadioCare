package View.CompteRenduView;

import java.util.Scanner;

import Controller.FacturationController;
import Entity.CompteRenduMedical;
import Entity.enums.CodeResultat;

public class ModifierCompteRenduUI {
    public void afficher(FacturationController controller, Scanner clavier) {
        try {
            System.out.println("\n--- MODIFIER UN COMPTE RENDU ---");

            System.out.print("ID du compte rendu : ");
            String id = clavier.nextLine();

            System.out.print("ID du rendez-vous : ");
            String idRdv = clavier.nextLine();

            System.out.print("Reference ordonnance (commence par ORD-) : ");
            String ordonnance = clavier.nextLine();

            System.out.print("Diagnostic textuel : ");
            String diagnostic = clavier.nextLine();

            System.out.println("Code resultat disponible :");
            for (CodeResultat code : CodeResultat.values()) {
                System.out.println("- " + code);
            }
            System.out.print("Code resultat : ");
            CodeResultat codeResultat =
                    CodeResultat.valueOf(clavier.nextLine().trim().toUpperCase());

            CompteRenduMedical compteRendu = new CompteRenduMedical();
            compteRendu.setID_CompteRenduMedical(id);
            compteRendu.setID_RDV(idRdv);
            compteRendu.setRefOrdonnanceTextuelle(ordonnance);
            compteRendu.setTranscriptionDiagnosticTextuel(diagnostic);
            compteRendu.setCodeResultat(codeResultat);

            System.out.println(
                    controller.modifierCompteRendu(id, compteRendu));
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : code resultat invalide.");
        }
    }
}
