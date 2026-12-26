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
        if (rendezVousService == null) {
            throw new IllegalArgumentException("Le service de rendez-vous est obligatoire.");
        }
        if (conflitService == null) {
            throw new IllegalArgumentException("Le service de conflits est obligatoire.");
        }
        this.rendezVousService = rendezVousService;
        this.conflitService = conflitService;
    }

    public void verifierConflits(RendezVous rendezVous) {
        try {
            conflitService.verifier(rendezVous);
            System.out.println("Aucun conflit détecté.");
        } catch (ConflitException e) {
            System.out.println("Conflit de planning : " + e.getMessage());
        } catch (EntiteIntrouvableException e) {
            System.out.println("Entité introuvable : " + e.getMessage());
        }
    }

    public void planifierRendezVous(RendezVous rendezVous) {
        try {
            rendezVousService.planifier(rendezVous);
            System.out.println("Le rendez-vous a été planifié avec succès.");
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        } catch (EntiteIntrouvableException e) {
            System.out.println("Entité introuvable : " + e.getMessage());
        } catch (ConflitException e) {
            System.out.println("Conflit de planning : " + e.getMessage());
        }
    }

    public void modifierRendezVous(RendezVous rendezVous) {
        try {
            rendezVousService.modifier(rendezVous);
            System.out.println("Le rendez-vous a été modifié avec succès.");
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        } catch (EntiteIntrouvableException e) {
            System.out.println("Entité introuvable : " + e.getMessage());
        } catch (ConflitException e) {
            System.out.println("Conflit de planning : " + e.getMessage());
        }
    }

    public void annulerRendezVous(String id) {
        try {
            rendezVousService.annuler(id);
            System.out.println("Le rendez-vous a été annulé.");
        } catch (EntiteIntrouvableException e) {
            System.out.println("Rendez-vous introuvable : " + e.getMessage());
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        }
    }

    public void demarrerRendezVous(String id) {
        try {
            rendezVousService.demarrer(id);
            System.out.println("Le rendez-vous a démarré.");
        } catch (EntiteIntrouvableException e) {
            System.out.println("Rendez-vous introuvable : " + e.getMessage());
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        }
    }

    public void terminerRendezVous(String id) {
        try {
            rendezVousService.terminer(id);
            System.out.println("Le rendez-vous est terminé.");
        } catch (EntiteIntrouvableException e) {
            System.out.println("Rendez-vous introuvable : " + e.getMessage());
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        } catch (ConflitException e) {
            System.out.println("Conflit de planning : " + e.getMessage());
        }
    }

    public RendezVous rechercherRendezVous(String id) {
        try {
            return rendezVousService.chercher(id);
        } catch (EntiteIntrouvableException e) {
            System.out.println("Rendez-vous introuvable : " + e.getMessage());
            return null;
        }
    }

    public List<RendezVous> getPlanningHebdomadaire(LocalDate lundi) {
        if (lundi == null) {
            System.out.println("Erreur : la date du lundi est obligatoire.");
            return List.of();
        }
        return rendezVousService.getPlanningHebdo(lundi);
    }

    public void afficherPlanningHebdomadaire(LocalDate lundi) {
        List<RendezVous> planning = getPlanningHebdomadaire(lundi);
        if (planning.isEmpty()) {
            System.out.println("Aucun rendez-vous planifié pour cette semaine.");
            return;
        }

        System.out.println("Planning hebdomadaire (" + planning.size() + " rendez-vous) :");
        for (RendezVous rendezVous : planning) {
            System.out.println(rendezVous);
        }
    }

    // Alias courts compatibles avec les autres contrôleurs du projet.
    public void planifier(RendezVous rendezVous) {
        planifierRendezVous(rendezVous);
    }

    public void modifier(RendezVous rendezVous) {
        modifierRendezVous(rendezVous);
    }

    public void annuler(String id) {
        annulerRendezVous(id);
    }

    public void demarrer(String id) {
        demarrerRendezVous(id);
    }

    public void terminer(String id) {
        terminerRendezVous(id);
    }

    public RendezVous rechercher(String id) {
        return rechercherRendezVous(id);
    }

    public List<RendezVous> getPlanningHebdo(LocalDate lundi) {
        return getPlanningHebdomadaire(lundi);
    }
}