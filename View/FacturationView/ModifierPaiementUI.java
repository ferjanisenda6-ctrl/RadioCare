package View.FacturationView;

import java.util.Scanner;

import Controller.FacturationController;
import Entity.Paiement;
import Entity.enums.ModePaiement;

public class ModifierPaiementUI {
    public void afficher(FacturationController controller, Scanner clavier) {
        try {
            System.out.print("ID paiement : ");
            String id = clavier.nextLine();
            System.out.print("Numero facture : ");
            int facture = Integer.parseInt(clavier.nextLine());
            System.out.print("Montant : ");
            double montant = Double.parseDouble(clavier.nextLine());
            System.out.println("Mode : ESPÈCES / CHÈQUE / CARTE / VIREMENT");
            String saisie = clavier.nextLine().trim().toUpperCase();
            ModePaiement mode = lireMode(saisie);

            System.out.print("Reference preuve (PRV-) : ");
            String preuve = clavier.nextLine();

            Paiement paiement = new Paiement(
                    id, facture, null, montant, mode, preuve);
            System.out.println(controller.modifierPaiement(id, paiement));
        } catch (Exception e) {
            System.out.println("Saisie invalide.");
        }
    }

    private ModePaiement lireMode(String saisie) {
        if (saisie.equals("ESPÈCES") || saisie.equals("ESPECES")) {
            return ModePaiement.ESPÈCES;
        }
        if (saisie.equals("CHÈQUE") || saisie.equals("CHEQUE")) {
            return ModePaiement.CHÈQUE;
        }
        if (saisie.equals("CARTE")) return ModePaiement.CARTE;
        if (saisie.equals("VIREMENT")) return ModePaiement.VIREMENT;
        throw new IllegalArgumentException("Mode invalide");
    }
}
