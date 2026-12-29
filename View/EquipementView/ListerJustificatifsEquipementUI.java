package View.EquipementView;

import java.util.List;
import java.util.Scanner;

import Controller.MaterielController;
import Entity.JustificatifEquipement;

public class ListerJustificatifsEquipementUI {
    public void afficher(MaterielController controller, Scanner clavier) {
        System.out.println("\n--- JUSTIFICATIFS D'UN EQUIPEMENT ---");
        System.out.print("Entrez l'ID de l'equipement : ");
        String idEquipement = clavier.nextLine().trim();

        if (idEquipement.isEmpty()) {
            System.out.println("Erreur : l'ID de l'equipement est obligatoire.");
            return;
        }

        List<JustificatifEquipement> justificatifs =
                controller.listerJustificatifsEquipement(idEquipement);

        if (justificatifs == null || justificatifs.isEmpty()) {
            System.out.println("Aucun justificatif trouve pour cet equipement.");
            return;
        }

        for (JustificatifEquipement justificatif : justificatifs) {
            System.out.println(justificatif);
        }
    }
}
