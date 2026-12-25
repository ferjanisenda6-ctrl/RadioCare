package Controller;

import java.time.YearMonth;
import java.util.List;

import Entity.ManipulateurRadio;
import Entity.MedecinRadiologue;
import Service.ManipService;
import Service.MedecinService;
import Service.RemunerationService;
import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;

public class PersonneController {
    private MedecinService medecinService;
    private ManipService manipulateurService;
    private RemunerationService remunerationService;

    public PersonneController(MedecinService medecinService, ManipService manipulateurService,
            RemunerationService remunerationService) {
        this.medecinService = medecinService;
        this.manipulateurService = manipulateurService;
        this.remunerationService = remunerationService;
    }

    // Médecins
    public void ajouterMedecin(MedecinRadiologue medecin) {
        try {
            medecinService.ajouter(medecin);
            System.out.println("Le médecin a été ajouté.");
        } catch (ValidationException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public void modifierMedecin(String id, MedecinRadiologue medecin) {
        try {
            medecinService.modifier(id, medecin);
            System.out.println("Les informations du médecin ont été modifiées.");
        } catch (ValidationException e) {
            System.out.println("Erreur : " + e.getMessage());
        } catch (EntiteIntrouvableException e) {
            System.out.println("Médecin introuvable : " + e.getMessage());
        }
    }

    public void supprimerMedecin(String id) {
        try {
            medecinService.supprimer(id);
            System.out.println("Le médecin a été supprimé.");
        } catch (ValidationException e) {
            System.out.println("Erreur : " + e.getMessage());
        } catch (EntiteIntrouvableException e) {
            System.out.println("Médecin introuvable : " + e.getMessage());
        }
    }

    public MedecinRadiologue rechercherMedecin(String id) {
        try {
            return medecinService.rechercher(id);
        } catch (EntiteIntrouvableException e) {
            System.out.println("Médecin introuvable : " + e.getMessage());
            return null;
        }
    }

    public List<MedecinRadiologue> listerMedecins() {
        return medecinService.lister();
    }

    public double calculerHonorairesMedecin(String idMedecin, YearMonth mois)
    {
        try {
            return remunerationService.honorairesMedecin(idMedecin, mois);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
            return 0;
        }
    }

    // Manipulateurs
    public void ajouterManipulateur(ManipulateurRadio manipulateur) {
        try {
            manipulateurService.ajouter(manipulateur);
            System.out.println("Le manipulateur radio a été ajouté.");
        } catch (ValidationException e) {
            System.out.println("Erreur : " + e.getMessage());
        } catch (ConflitException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public void modifierManipulateur(String id, ManipulateurRadio manipulateur) {
        try {
            manipulateurService.modifier(id, manipulateur);
            System.out.println("Les informations du manipulateur ont été modifiées.");
        } catch (ValidationException e) {
            System.out.println("Erreur : " + e.getMessage());
        } catch (EntiteIntrouvableException e) {
            System.out.println("Manipulateur introuvable : " + e.getMessage());
        }
    }

    public void supprimerManipulateur(String id) {
        try {
            manipulateurService.supprimer(id);
            System.out.println("Le manipulateur radio a été supprimé.");
        } catch (ValidationException e) {
            System.out.println("Erreur : " + e.getMessage());
        } catch (EntiteIntrouvableException e) {
            System.out.println("Manipulateur introuvable : " + e.getMessage());
        }
    }

    public ManipulateurRadio rechercherManipulateur(String id) {
        try {
            return manipulateurService.rechercher(id);
        } catch (EntiteIntrouvableException e) {
            System.out.println("Manipulateur introuvable : " + e.getMessage());
            return null;
        }
    }

    public List<ManipulateurRadio> listerManipulateurs() {
        return manipulateurService.lister();
    }

    public double calculerSalaireManipulateur(String idManipulateur, YearMonth mois)
    {
        try {
            return remunerationService.salaireManipulateur(idManipulateur, mois);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
            return 0;
        }
    }
}
