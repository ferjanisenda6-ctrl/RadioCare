package View.ExamenView;

import java.util.Scanner;

import Controller.ExamenController;
import Entity.Examen;
import Entity.enums.Libelle;


public class AjouterExamenUI {
    public void afficher(ExamenController examenController,Scanner clavier){
        try{
            System.out.println("\n ---AJOUT D4UN EXAMEN---");

            System.out.println("code acte : ");
            String codeActe =clavier.nextLine();

            System.out.println("Libelle disponible :");
            for(Libelle valeur : Libelle.values()){
                System.out.println("- "+valeur);
            }
            System.out.print("Entrez le libelle : ");
            Libelle libelle = Libelle.valueOf(
                    clavier.nextLine().trim().toUpperCase()
            );

            System.out.print("Duree estimee en minutes : ");
            int duree = Integer.parseInt(clavier.nextLine());

            System.out.print("Tarif HT : ");
            double tarif = Double.parseDouble(clavier.nextLine());

            Examen examen = new Examen(
                    null,
                    codeActe,
                    libelle,
                    duree,
                    tarif,
                    0.0
            );

            String resultat = examenController.ajouterExamen(examen);
            System.out.println(resultat);

        } catch (NumberFormatException e) {
            System.out.println("Erreur : duree et tarif doivent etre numeriques.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : libelle invalide.");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        
    } 
    
}
