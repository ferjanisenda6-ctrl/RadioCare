package View.PatientView;


import Controller.PatientController;
import Entity.Patient;
import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.ValidationException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class AjouterPatientUI {

    public void afficher(PatientController controller, Scanner clavier) {
        try{
            System.out.println("\n--- AJOUTER UN PATIENT ---");

            System.out.print("Entrez le CIN : ");
            String cin = clavier.nextLine();

            System.out.print("Entrez le Nom : ");
            String nom = clavier.nextLine();

            System.out.print("Entrez le Prenom : ");
            String prenom = clavier.nextLine();

            System.out.print("Entrez la Date de Naissance (ex: 01/01/1990) : ");
            String dateNaissance = clavier.nextLine();
            DateTimeFormatter formateur=DateTimeFormatter.ofPattern("dd/MM/yyyy");//comme si on attend le format du dd/MM/yyyy 

            System.out.print("Entrez le Telephone : ");
            String tel = clavier.nextLine();

            System.out.print("Entrez l'Email : ");
            String email = clavier.nextLine();

            System.out.print("Entrez les Contre-indications (ou tapez 'aucune') : ");
            String contreInd = clavier.nextLine();

            // On pose la question pour l'Assurance (int)
            System.out.print("Entrez le Numero d'Assurance : ");
            int numAssurance = Integer.parseInt(clavier.nextLine()); // Transforme le texte en entier

            // On pose la question pour le Solde (double)
            System.out.print("Entrez le Solde du compte : ");
            double solde = Double.parseDouble(clavier.nextLine()); // Transforme le texte en nombre à virgule

            // === CREATION DU PATIENT ===
            Patient p = new Patient();
                
            p.setCIN_Matricule(cin);
            p.setNom(nom);
            p.setPrenom(prenom);
            p.setDateNaissance(LocalDate.parse(dateNaissance, formateur));
            p.setTelephone(tel);
            p.setEmail(email);
            p.setContreIndication(contreInd);
            p.setNumAssurance(numAssurance);
            p.setSoldeCompte(solde);
            
            // On envoie le patient rempli au contrôleur
            
                
            System.out.println(controller.ajouterPatient(p));
        } catch (DateTimeParseException e) {
            System.out.println("Erreur : Format de date incorrect (utilisez JJ/MM/AAAA).");
        } catch (NumberFormatException e) {
            System.out.println("Erreur : Vous devez taper des chiffres pour l'assurance et le solde !");
            clavier.nextLine(); 
        } catch (ValidationException e) {
            System.out.println("Erreur : " + e.getMessage());
        }catch (ConflitException e) {
                System.out.println("Impossible d'ajouter : " + e.getMessage());
        }
    }
}