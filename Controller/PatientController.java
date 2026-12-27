package Controller;

import java.util.List;

import Entity.Examen;
import Entity.FactureMedicale;
import Entity.FichePatient;
import Entity.Patient;
import Service.PatientService;
import Service.ExceptionsServices.*;

public class PatientController {
    private PatientService patientService ;

    //constructeur :
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    //l'ajout d'un patient
    public String ajouterPatient (Patient nouveuPatient)throws ValidationException,ConflitException{
        try{
            patientService.ajouter(nouveuPatient);
            return "le nouveau patient a ete enregistre dans le système avec succes ";
        }catch(ValidationException e){
            return "il manque quelques informations :"+e.getMessage();
        }catch(ConflitException e){
            return e.getMessage()+" : verifier quelques informations ";
        }
    }

    //Modifier patient 
    public String modifierPatient(String cin, Patient nouvellesInfos) {
        try {
            patientService.modifier(cin, nouvellesInfos); 
            return "Les informations du patient ont ete mises à jour ";
        } catch (Exception e) {
            return "Erreur lors de la modification : " + e.getMessage();
        }
    }

    // ensuite on va traiter supprimerPatient 
    public String supprimerPatient(String CIN){
        if (CIN == null) {
            return "Erreur : aucun patient selectionne";
        }
        try{
            if (patientService.rechercher(CIN) == null) {
                return "Erreur : aucun patient selectionne";
            }
            patientService.supprimer(CIN);
            return "le patient avec un CIN = "+CIN+" a ete supprimer du systeme ";
            
        }catch(EntiteIntrouvableException e){
            return "on ne peut pas supprimer le dossier du patient(CIN="+CIN+" )  : "+e.getMessage();
        }
    }

    //afficher un patient 
    public String chercherPatient(String CIN){
        try{
            Patient patient = patientService.rechercher(CIN);
            if (patient==null){
                return "le patient avec CIN = "+CIN+" n'existe pas dans le systeme ";
            }else{
                return "** les informations du patient ** \n l'identifiant : CIN = "+CIN+
                        "\nle nom est "+patient.getNom()+" et le prenom "+patient.getPrenom()+
                        "\n N° de telephone  : " + patient.getTelephone()+
                        "\n **************\n";
            }
        }catch(EntiteIntrouvableException e){
            return "Erreur : le patient avec CIN = "+CIN+" n'existe pas dans le systeme ";
        }
    }

    //la liste des patients qui existent dans le systeme 
    public void listerPatients() {
        List<Patient> liste = patientService.lister();
        
        if (liste.isEmpty()) {
            System.out.println("Notre registre est vide, il n'y a aucun patient d'enregistre pour le moment.");
        } else {
            System.out.println("Registre de nos patients (" + liste.size() + " inscrits) .");
            for (Patient p: liste){
                System.out.println("Non: " + p.getNom() + " , Prenom: " + p.getPrenom() + " (CIN : " + p.getCIN_Matricule() + ")");
            }
            System.out.println("**********\n");
        }
    }


    //l'affichage de la fiche du patient 
    public void afficherFichePatient(String CIN){
        try{

            //l'affichage complet du fiche patient 
            FichePatient fiche =patientService.getficheComplete(CIN);
            System.out.println("*** DOSSIER COMPLET ****");

            System.out.println("----les informations personnelles ----");
            System.out.println("Patient : " + fiche.getNom() + " " + fiche.getPrenom() + " (CIN : " + fiche.getCIN() + ")");
            System.out.println("Telephone : " + fiche.getTelephone());
            System.out.println("---------------------------------------------------------");
            
            System.out.println("--- HISTORIQUE MEDICAL ---");
            System.out.println("Nombre de rendez-vous effectues : " + fiche.getNombreRDV());
            
            List<Examen> examens = fiche.getHistoriqueExamensIDs();
            if (examens.isEmpty()) {
                System.out.println("Aucun examen enregistre pour ce patient.");
            } else {
                System.out.println("Liste des examens (" + examens.size() + ") :");
                for (Examen ex : examens){
                    System.out.println(" Examen ID : " + ex.getID_Examen()); 
                }
            }
            System.out.println("---------------------------------------------------------");
            
            System.out.println(" --- BILAN FINANCIER ---");
            System.out.println("Nombre de factures       : " + fiche.getNombreFactures());
            System.out.println("Montant total facture    : " + fiche.getTotalFacture() + " DT");
            System.out.println("Prise en charge (CNAM)   : " + fiche.getTotalAssurance() + " DT");
            System.out.println("Part à la charge patient : " + fiche.getTotalPatient() + " DT");
            
            if (fiche.getResteAPayer() > 0) {
                System.out.println("\n Attention : Il reste " + fiche.getResteAPayer() + " DT impayes.");
            } else {
                System.out.println("\n Ce patient est parfaitement à jour dans ses paiements.");
            }
            
            System.out.println("---Plus de details ");
            List<FactureMedicale> factures = fiche.getFactures();
            if (!factures.isEmpty()) {
                System.out.println("\nDetail des factures :");
                for (FactureMedicale f : factures){
                    System.out.println(" Facture n° " + f.getNumFacture() + " | Montant : " + f.getMontantTTC() + " DT");
                }
            }

            System.out.println("************");

        }catch(EntiteIntrouvableException e){
            System.out.println("je ne peux pas ouvrir ce dossier parce que :"+e.getMessage());
        }
    }

}

