package View.EquipementView;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Controller.MaterielController;
import Entity.JustificatifEquipement;
import Entity.enums.TypeJustificatif;

public class AjouterJustificatifUI {
    public void afficher(MaterielController controller,Scanner clavier){
        try{
            System.out.println("\n---AJOUTER UN JUSTIFICATIF / FACTURE ---");
            System.out.println("Entrez l'id de l'equipement: ");
            String idEquipement=clavier.nextLine().trim();

            System.out.println("Types de justificatif disponibles :");
            for(TypeJustificatif t:TypeJustificatif.values()){
                System.out.println("- "+t);

            }
            System.out.println("Entrez le type: ");
            TypeJustificatif typeJustificatif=TypeJustificatif.valueOf(clavier.nextLine().trim().toUpperCase());
            System.out.print("Entrez la reference normee (ex: PJ-2026-001 ou FAC-2026-001) : ");
            String reference = clavier.nextLine().trim().toUpperCase();
            System.out.println("Entrez la description (detail de la piece ou motif) : ");
            String description=clavier.nextLine().trim();

            System.out.println("Entrez la date de saisie(AAAA-MM-JJ,vide aujourd'hui");
            String saisieDate=clavier.nextLine().trim();
            LocalDate dateSaisie=saisieDate.isEmpty() ? LocalDate.now():LocalDate.parse(saisieDate);
            double montant = 0.0;
            if (typeJustificatif == TypeJustificatif.FACTURE_PIECE_RECHANGE) {
                System.out.print("Entrez le montant de la facture : ");
                montant = Double.parseDouble(clavier.nextLine().trim().replace(',', '.'));
            }

            JustificatifEquipement justificatif = new JustificatifEquipement(
                    null,
                    idEquipement,
                    typeJustificatif,
                    reference,
                    description,
                    dateSaisie,
                    montant
            );
            System.out.println(controller.ajouterJustificatif(justificatif));

        } catch (DateTimeParseException e) {
            System.out.println("Erreur : format de date invalide (attendu : AAAA-MM-JJ).");
        } catch (NumberFormatException e) {
            System.out.println("Erreur : le montant doit etre un nombre valide.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : type de justificatif invalide.");
        }

        }
}


