package View.FacturationView;

import java.time.LocalDate;
import java.util.Scanner;

import Controller.FacturationController;
import Entity.Paiement;
import Entity.enums.ModePaiement;

public class EnregistrerPaiementUI {
    public void afficher(FacturationController controller, Scanner clavier) {
        try {
            System.out.print("Numero facture : ");
            int facture = Integer.parseInt(clavier.nextLine());
            System.out.print("Montant : ");
            double montant = Double.parseDouble(clavier.nextLine());
            System.out.println("Mode : ESPÈCES / CHÈQUE / CARTE / VIREMENT");
            String saisieMode = clavier.nextLine().trim().toUpperCase();

            ModePaiement mode;
            if (saisieMode.equals("ESPÈCES") || saisieMode.equals("ESPECES")) {
                mode = ModePaiement.ESPÈCES;
            } else if (saisieMode.equals("CHÈQUE") || saisieMode.equals("CHEQUE")) {
                mode = ModePaiement.CHÈQUE;
            } else if (saisieMode.equals("CARTE")) {
                mode = ModePaiement.CARTE;
            } else if (saisieMode.equals("VIREMENT")) {
                mode = ModePaiement.VIREMENT;
            } else {
                throw new IllegalArgumentException("Mode invalide");
            }

            System.out.print("Reference preuve (PRV-) : ");
            String preuve = clavier.nextLine();

            Paiement paiement = new Paiement(
                    null, facture, LocalDate.now(), montant, mode, preuve);
            System.out.println(controller.enregistrerPaiement(paiement));
        } catch (Exception e) {
            System.out.println("Saisie invalide.");
        }
    }
}
