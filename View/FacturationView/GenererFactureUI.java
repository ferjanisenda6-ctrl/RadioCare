package View.FacturationView;

import java.util.Scanner;

import Controller.FacturationController;

public class GenererFactureUI {
    public void afficher(FacturationController controller, Scanner clavier) {
        System.out.print("ID RDV : ");
        controller.creerFacture(clavier.nextLine());
    }
}
