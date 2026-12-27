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

    // Medecins
    public String ajouterMedecin(MedecinRadiologue medecin) {
        try {
            medecinService.ajouter(medecin);
            return "Le medecin a ete ajoute";
        } catch (ValidationException e) {
            return "Erreur : " + e.getMessage();
        }
    }

    public String modifierMedecin(String id, MedecinRadiologue medecin) {
        try {
            medecinService.modifier(id, medecin);
            return "Les informations du medecin ont ete modifiees";
        } catch (ValidationException e) {
            return "Erreur : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Medecin introuvable : " + e.getMessage();
        }
    }

    public String supprimerMedecin(String id) {
        try {
            medecinService.supprimer(id);
            return "Le medecin a ete supprime";
        } catch (ValidationException e) {
            return "Erreur : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Medecin introuvable : " + e.getMessage();
        }
    }

    public MedecinRadiologue rechercherMedecin(String id) {
        try {
            return medecinService.rechercher(id);
        } catch (EntiteIntrouvableException e) {
            System.out.println("Medecin introuvable : " + e.getMessage());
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
    public String ajouterManipulateur(ManipulateurRadio manipulateur) {
        try {
            manipulateurService.ajouter(manipulateur);
            return "Le manipulateur radio a ete ajoute";
        } catch (ValidationException e) {
            return "Erreur : " + e.getMessage();
        } catch (ConflitException e) {
            return "Erreur : " + e.getMessage();
        }
    }

    public String modifierManipulateur(String id, ManipulateurRadio manipulateur) {
        try {
            manipulateurService.modifier(id, manipulateur);
            return "Les informations du manipulateur ont ete modifiees";
        } catch (ValidationException e) {
            return "Erreur : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Manipulateur introuvable : " + e.getMessage();
        }
    }

    public String supprimerManipulateur(String id) {
        try {
            manipulateurService.supprimer(id);
            return "Le manipulateur radio a ete supprime";
        } catch (ValidationException e) {
            return "Erreur : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Manipulateur introuvable : " + e.getMessage();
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
