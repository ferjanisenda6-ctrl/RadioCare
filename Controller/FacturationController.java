package Controller;


import java.util.ArrayList;
import java.util.List;

import DAO.CompteRenduDao;
import Entity.FactureMedicale;
import Entity.RendezVous;
import Entity.enums.StatutPaiement;
import Service.ComptabiliteService;
import Service.CompteRenduService;
import Service.FactureService;
import Service.PaiementService;
import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;
import Service.ExceptionsServices.ValidationException;

public class FactureController {
    private final FactureService factureService;
    private final CompteRenduService compteRenduService;
    private final PaiementService paiementService;
    

    

    public FactureController(FactureService factureService, CompteRenduService compteRenduService,
            PaiementService paiementService) {
        this.factureService = factureService;
        this.compteRenduService = compteRenduService;
        this.paiementService = paiementService;
    }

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

    public void ajouterFacture(FactureMedicale facture) {
        try {
            factureService.ajouter(facture);
            System.out.println("La facture a ete ajoutee.");
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        } catch (EntiteIntrouvableException e) {
            System.out.println("Entite introuvable : " + e.getMessage());
        } catch (ConflitException e) {
            System.out.println("Conflit de facturation : " + e.getMessage());
        }
    }

    public void modifierFacture(String id, FactureMedicale facture) {
        try {
            factureService.modifier(id, facture);
            System.out.println("La facture a ete modifiee.");
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        } catch (EntiteIntrouvableException e) {
            System.out.println("Facture introuvable : " + e.getMessage());
        }
    }

    public void supprimerFacture(String id) {
        try {
            factureService.supprimer(id);
            System.out.println("La facture a ete supprimee.");
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
        } catch (EntiteIntrouvableException e) {
            System.out.println("Facture introuvable : " + e.getMessage());
        }
    }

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

    public FactureMedicale rechercherFacture(int numFacture) {
        FactureMedicale facture = factureService.rechercher(numFacture);
        if (facture == null) {
            System.out.println("Facture introuvable : n° " + numFacture);
        }
        return facture;
    }

    public List<FactureMedicale> listerFactures() {
        return factureService.lister();
    }

    public void afficherFactures() {
        List<FactureMedicale> factures = listerFactures();
        if (factures.isEmpty()) {
            System.out.println("Aucune facture enregistree.");
            return;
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

    public void marquerFacturesEnRetard(int nombreJours) {
        try {
            factureService.marquerEnRetard(nombreJours);
            System.out.println("Les factures en retard ont ete mises à jour.");
        } catch (ValidationException e) {
            System.out.println("Erreur de validation : " + e.getMessage());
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

<<<<<<< Updated upstream:Controller/FacturationController.java
=======
    public String getBilanMensuel(YearMonth mois) {
        try{
            return comptabiliteService.bilanMensuel(mois);

        }catch (ValidationException e){
            return e.getMessage();
        }
        
    }

    public void afficherBilanMensuel(YearMonth mois) {
        String bilan = getBilanMensuel(mois);
        if (!bilan.isEmpty()) {
            System.out.println(bilan);
        }
    }
>>>>>>> Stashed changes:Controller/FactureController.java

}
