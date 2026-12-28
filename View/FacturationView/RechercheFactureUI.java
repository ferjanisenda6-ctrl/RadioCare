package View.FacturationView;

import java.util.Scanner;

import Controller.FacturationController;
import Entity.FactureMedicale;

public class RechercheFactureUI {
    public void afficher(FacturationController controller, Scanner clavier) {
        System.out.print("Numero facture : ");
        FactureMedicale facture =
                controller.rechercherFacture(clavier.nextLine());
        if (facture != null) {
            System.out.println(facture);
        }
    }
}
