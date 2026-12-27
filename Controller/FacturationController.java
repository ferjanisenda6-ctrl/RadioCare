package Controller;


import java.util.ArrayList;
import java.util.List;

import Entity.CompteRenduMedical;
import Entity.FactureMedicale;
import Entity.Paiement;
import Entity.RendezVous;
import Entity.enums.StatutPaiement;

import Service.CompteRenduService;
import Service.FactureService;
import Service.PaiementService;
import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;

public class FacturationController {
    private final FactureService factureService;
    private final CompteRenduService compteRenduService;
    private final PaiementService paiementService;
    
    public FacturationController(FactureService factureService, CompteRenduService compteRenduService,
            PaiementService paiementService) {
        this.factureService = factureService;
        this.compteRenduService = compteRenduService;
        this.paiementService = paiementService;
    }
    // creation de'une nouvelle facture
    public FactureMedicale creerFacture(String idRdv) {
        try {
            FactureMedicale facture = factureService.creerFacture(idRdv);
            System.out.println("La facture n° " + facture.getNumFacture() + " a ete creee.");
            return facture;
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        } catch (EntiteIntrouvableException e) {
            System.out.println("Entite introuvable : " + e.getMessage());
        } catch (ConflitException e) {
            System.out.println("Conflit de facturation : " + e.getMessage());
        }
        return null;
    }
    //la creation d'une facture depuis  un rdv
    public FactureMedicale genererDepuisRdv(RendezVous rendezVous) {
        try {
            FactureMedicale facture = factureService.genererDepuisRdv(rendezVous);
            System.out.println("La facture n° " + facture.getNumFacture() + " a ete generee.");
            return facture;
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        } catch (EntiteIntrouvableException e) {
            System.out.println("Entite introuvable : " + e.getMessage());
        } catch (ConflitException e) {
            System.out.println("Conflit de facturation : " + e.getMessage());
        }
        return null;
    }

    
    public String ajouterFacture(FactureMedicale facture) {
        try {
            factureService.ajouter(facture);
            return "La facture a ete ajoutee.";
        } catch (ValidationException e) {
            return "Erreur de validation : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Entite introuvable : " + e.getMessage();
        } catch (ConflitException e) {
            return "Conflit de facturation : " + e.getMessage();
        }
    }
//la modification d'une facture
    public String modifierFacture(String id, FactureMedicale facture) {
        try {
            factureService.modifier(id, facture);
            return "La facture a ete modifiee.";
        } catch (ValidationException e) {
            return "Erreur de validation : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Facture introuvable : " + e.getMessage();
        }
    }

    public String supprimerFacture(String id) {
        try {
            factureService.supprimer(id);
            return "La facture a ete supprimee.";
        } catch (ValidationException e) {
            return "Erreur de validation : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Facture introuvable : " + e.getMessage();
        }
    }
//Rechercher une facture par son numéro
    public FactureMedicale rechercherFacture(String id) {
        try {
            return factureService.rechercher(id);
        } catch (EntiteIntrouvableException e) {
            System.out.println("Facture introuvable : " + e.getMessage());
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        }
        return null;
    }
//Afficher toutes les factures
    public List<FactureMedicale> listerFactures() {
        return factureService.lister();
    }

    public void afficherFactures() {
        List<FactureMedicale> factures = listerFactures();
        if (factures.isEmpty()) {
            System.out.println("Aucune facture enregistree.");
        }
        System.out.println("Liste des factures (" + factures.size() + ") :");
        for (FactureMedicale facture : factures) {
            System.out.println(facture);
        }
    }

    public List<FactureMedicale> getFacturesPatient(String cin) {
        try {
            return factureService.getFacturesPatient(cin);
        } catch (EntiteIntrouvableException e) {
            System.out.println("Patient introuvable : " + e.getMessage());
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        }
        return new ArrayList<>();
    }

    public List<FactureMedicale> getFacturesParStatut(StatutPaiement statut) {
        try {
            return factureService.getFacturesParStatut(statut);
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public String marquerFacturesEnRetard(int nombreJours) {
        try {
            factureService.marquerEnRetard(nombreJours);
            return "Les factures en retard ont ete mises à jour.";
        } catch (ValidationException e) {
            return"Erreur de validation : " + e.getMessage();
        }
    }

    public double getBilanPatient(String cin) {
        try {
            return factureService.getBilanPatient(cin);
        } catch (EntiteIntrouvableException e) {
            System.out.println("Patient introuvable : " + e.getMessage());
            return 0;
        }
    }
    //Enregistrer le paiement d'une facture
    public String enregistrerPaiement(Paiement paiement){
        if (paiement == null) {
            System.out.println("Erreur : le paiement est obligatoire.");
            return "Erreur : paiement obligatoire";
        }
        try {
            paiementService.enregistrerPaiment(
                    paiement.getNumFacture(),
                    paiement.getMontantRecu(),
                    paiement.getModePaiement(),
                    paiement.getReferenceTextuellePreuve());
            System.out.println("Le paiement a ete enregistre.");
            return "Paiement enregistre";
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
            return "Erreur de validation : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            System.out.println("Entite introuvable : " + e.getMessage());
            return "Entite introuvable : " + e.getMessage();
        }
    }

    public String modifierPaiement(String id, Paiement paiement) {
        try {
            paiementService.modifier(id, paiement);
            return "Le paiement a ete modifie";
        } catch (ValidationException e) {
            return "Erreur de validation : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Paiement introuvable : " + e.getMessage();
        }
    }

    public String supprimerPaiement(String id) {
        try {
            paiementService.supprimer(id);
            return "Le paiement a ete supprime";
        } catch (ValidationException e) {
            return "Erreur de validation : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Paiement introuvable : " + e.getMessage();
        }
    }

    public Paiement rechercherPaiement(String id) {
        try {
            return paiementService.rechercher(id);
        } catch (EntiteIntrouvableException e) {
            System.out.println("Paiement introuvable : " + e.getMessage());
            return null;
        }
    }

    public List<Paiement> listerPaiements() {
        return paiementService.lister();
    }

    //Consulter le montant restant à payer
    public double getResteAPayer(String NumFacture){
        if (NumFacture == null || NumFacture.isBlank()) {
            System.out.println("Erreur : le numero de facture est obligatoire.");
            return 0;
        }
        try {
            int numFacture = Integer.parseInt(NumFacture);
            FactureMedicale facture = factureService.rechercher(String.valueOf(numFacture));
            double totalPaye = 0;
            
            for (Paiement paiement : paiementService.lister()) {
                if (paiement.getNumFacture() == numFacture) {
                    totalPaye += paiement.getMontantRecu();
                }
            }
            double reste = facture.getPartPatient() - totalPaye;
            return reste < 0 ? 0 : reste;
        } catch (NumberFormatException e) {
            System.out.println("Erreur : le numero de facture doit etre numerique.");
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        } catch (EntiteIntrouvableException e) {
            System.out.println("Facture introuvable : " + e.getMessage());
        }
        return 0;
    }
    //Créer un compte rendu médical associé à un RDV
    public String creerCompteRendu(CompteRenduMedical compteRenduMedical){
        if (compteRenduMedical == null) {
            System.out.println("Erreur : le compte rendu medical est obligatoire.");
            return "Erreur : compte rendu obligatoire";
        }
        try {
            compteRenduService.creerPourRdv(
                    compteRenduMedical.getID_RDV(),
                    compteRenduMedical.getRefOrdonnanceTextuelle(),
                    compteRenduMedical.getTranscriptionDiagnosticTextuel(),
                    compteRenduMedical.getCodeResultat());
            CompteRenduMedical cree = compteRenduService.getCompteRenduParRdv(
                    compteRenduMedical.getID_RDV());
            System.out.println("Le compte rendu medical a ete cree.");
            return cree.getID_CompteRenduMedical();
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
            return "Erreur de validation : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            System.out.println("Entite introuvable : " + e.getMessage());
            return "Entite introuvable : " + e.getMessage();
        }
    }

    public String modifierCompteRendu(String id,
            CompteRenduMedical compteRendu) {
        try {
            compteRenduService.modifier(id, compteRendu);
            return "Le compte rendu a ete modifie";
        } catch (ValidationException e) {
            return "Erreur de validation : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Compte rendu introuvable : " + e.getMessage();
        }
    }

    public String supprimerCompteRendu(String id) {
        try {
            compteRenduService.supprimer(id);
            return "Le compte rendu a ete supprime";
        } catch (ValidationException e) {
            return "Erreur de validation : " + e.getMessage();
        } catch (EntiteIntrouvableException e) {
            return "Compte rendu introuvable : " + e.getMessage();
        }
    }

    public CompteRenduMedical rechercherCompteRendu(String id) {
        try {
            return compteRenduService.rechercher(id);
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
            return null;
        } catch (EntiteIntrouvableException e) {
            System.out.println("Compte rendu introuvable : " + e.getMessage());
            return null;
        }
    }

    public List<CompteRenduMedical> listerComptesRendus() {
        return compteRenduService.lister();
    }
}
