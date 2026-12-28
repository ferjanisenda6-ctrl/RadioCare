package Controller;

import java.time.LocalDate;
import java.util.List;

import Entity.RendezVous;
import Service.ConflitService;
import Service.RendezVousService;
import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;

public class PlanningController {
    private final RendezVousService rendezVousService;
    private final ConflitService conflitService;

    public PlanningController(RendezVousService rendezVousService, ConflitService conflitService) {
        this.rendezVousService = rendezVousService;
        this.conflitService = conflitService;
    }

    public String verifierConflits(RendezVous rendezVous) {
        try {
            conflitService.verifier(rendezVous);
            return "Aucun conflit detecte" ;
        } catch (ConflitException e) {
            return "Conflit de planning : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Entite introuvable : " + e.getMessage();
        }
    }
    

    public String planifierRendezVous(RendezVous rendezVous) {
        try {
            rendezVousService.planifier(rendezVous);
            return "Le rendez-vous a ete planifie avec succès.";
        } catch (ValidationException e) {
            return "Erreur de validation : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Entite introuvable : " + e.getMessage();
        } catch (ConflitException e) {
            return "Conflit de planning : " + e.getMessage();
        }
    }

    public String modifierRendezVous(RendezVous rendezVous) {
        try {
            rendezVousService.modifier(rendezVous.getID_RDV(),rendezVous);
            return "Le rendez-vous a ete modifie avec succès";
        } catch (ValidationException e) {
            return "Erreur de validation : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Entite introuvable : " + e.getMessage();
        } catch (ConflitException e) {
            return "Conflit de planning : " + e.getMessage();
        }
    }

    public String supprimerRendezVous(String id) {
        try {
            rendezVousService.supprimer(id);
            return "Le rendez-vous a ete supprime";
        } catch (EntiteIntrouvableException e) {
            return "Rendez-vous introuvable : " + e.getMessage();
        } catch (ValidationException e) {
            return "Erreur de validation : " + e.getMessage();
        }
    }

    public List<RendezVous> listerRendezVous() {
        return rendezVousService.lister();
    }

    public String annulerRendezVous(String id) {
        try {
            rendezVousService.annuler(id);
            return "Le rendez-vous a ete annule ";
        } catch (EntiteIntrouvableException e) {
            return "Rendez-vous introuvable : " + e.getMessage();
        } catch (ValidationException e) {
            return "Erreur de validation : " + e.getMessage();
        }
    }

    public String demarrerRendezVous(String id) {
        try {
            rendezVousService.demarrer(id);
            return "Le rendez-vous a demarre";
        } catch (EntiteIntrouvableException e) {
            return "Rendez-vous introuvable : " + e.getMessage();
        } catch (ValidationException e) {
            return "Erreur de validation : " + e.getMessage();
        }
    }

    public String terminerRendezVous(String id) {
        try {
            rendezVousService.terminer(id);
            return "Le rendez-vous est termine";
        } catch (EntiteIntrouvableException e) {
            return "Rendez-vous introuvable : " + e.getMessage();
        } catch (ValidationException e) {
            return "Erreur de validation : " + e.getMessage();
        } catch (ConflitException e) {
            return "Conflit de planning : " + e.getMessage();
        }
    }

    public RendezVous rechercherRendezVous(String id) {
        try {
            return rendezVousService.rechercher(id);
        } catch (EntiteIntrouvableException e) {
            System.out.println("Rendez-vous introuvable : " + e.getMessage());
            return null;
        }
    }

    public List<RendezVous> getPlanningHebdomadaire(LocalDate lundi) {
        if (lundi == null) {
            System.out.println("Erreur : la date du lundi est obligatoire");
            return List.of();
        }
        return rendezVousService.getPlanningHebdo(lundi);
    }

    public void afficherPlanningHebdomadaire(LocalDate lundi) {
        List<RendezVous> planning = getPlanningHebdomadaire(lundi);
        if (planning.isEmpty()) {
            System.out.println();
        }
        System.out.println("Planning hebdomadaire (" + planning.size() + " rendez-vous) :");
        for (RendezVous rendezVous : planning) {
            System.out.println(rendezVous);
        }
    }

}