package View.MedecinView;

import java.util.List;

import Controller.PersonneController;
import Entity.MedecinRadiologue;

public class ListerMedecinsUI {
    public void afficher(PersonneController controller) {
        List<MedecinRadiologue> medecins = controller.listerMedecins();
        System.out.println("****LISTE DE TOUS LES MEDECINS****");
        if (medecins.isEmpty()) {
            System.out.println("Aucun médecin enregistré.");
            return;
        }
        for (MedecinRadiologue medecin : medecins) {
            RechercheMedecinUI.afficherMedecin(medecin);
        }
    }
}
