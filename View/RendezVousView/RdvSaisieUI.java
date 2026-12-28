package View.RendezVousView;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

import Entity.RendezVous;
import Entity.enums.StatutRDV;

public class RdvSaisieUI {
    public static RendezVous saisir(String id, Scanner clavier) {
        System.out.print("Date (AAAA-MM-JJ) : ");
        LocalDate date = LocalDate.parse(clavier.nextLine());
        System.out.print("Heure debut (HH:mm) : ");
        LocalTime heure = LocalTime.parse(clavier.nextLine());
        System.out.print("Duree minutes : ");
        int duree = Integer.parseInt(clavier.nextLine());
        System.out.print("CIN patient : ");
        String patient = clavier.nextLine();
        System.out.print("ID medecin : ");
        String medecin = clavier.nextLine();
        System.out.print("ID manipulateur : ");
        String manipulateur = clavier.nextLine();
        System.out.print("ID salle : ");
        String salle = clavier.nextLine();
        System.out.print("ID examen : ");
        String examen = clavier.nextLine();

        return new RendezVous(
                id, date, heure, duree, patient, medecin,
                manipulateur, salle, examen, StatutRDV.PLANIFIEE);
    }
}
