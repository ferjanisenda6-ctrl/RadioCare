package Entity;

import java.util.List;
import java.util.Objects;

import Entity.enums.Habilitations;

public class ManipulateurRadio {
    private String ID_manip;
    private int CIN;
    private String nom,prenom;
    private List<Habilitations> habilitations;
    private double TarifHoraire;
    private boolean StatutDispo;
    private int nbGardesMois;

    public ManipulateurRadio(){} //construteur vide : pour JSON

    
    public ManipulateurRadio(String iD_manip, int cIN, String nom, String prenom, List<Habilitations> habilitations,
            double tarifHoraire, boolean statutDispo,int nbGardesMois) {
        this.ID_manip = iD_manip;
        this.CIN = cIN;
        this.nom = nom;
        this.prenom = prenom;
        this.habilitations = habilitations;
        this.TarifHoraire = tarifHoraire;
        this.StatutDispo = statutDispo;
        this.nbGardesMois = nbGardesMois;
    }//constructeur parametre pour le code


    // Getters and Setters
    public String getID_manip() {
        return ID_manip;
    }
    public void setID_manip(String iD_manip) {
        this.ID_manip = iD_manip;
    }
    public int getCIN() {
        return CIN;
    }
    public void setCIN(int cIN) {
        this.CIN = cIN;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    public List<Habilitations> getHabilitations() {
        return this.habilitations ;
    }
    public void setHabilitations(List<Habilitations> habilitations) {
        this.habilitations = habilitations;
    }
    public double getTarifHoraire() {
        return TarifHoraire;
    }
    public void setTarifHoraire(double tarifHoraire) {
        this.TarifHoraire = tarifHoraire;
    }
    public boolean isStatutDispo() {
        return StatutDispo;
    }
    public void setStatutDispo(boolean statutDispo) {
        this.StatutDispo = statutDispo;
    }
    public int getNbGardesMois() {
        return nbGardesMois;
    }
    // Override toString method for better representation
    @Override
    public String toString() {
        return "ManipulateurRadio [ID_manip=" + ID_manip + ", CIN=" + CIN + ", nom=" + nom + ", prenom=" + prenom
                + ", habilitations=" + habilitations + ", TarifHoraire=" + TarifHoraire + ", StatutDispo=" + StatutDispo
                + ", getID_manip()=" + getID_manip() + ", getCIN()=" + getCIN() + ", getNom()=" + getNom()
                + ", getPrenom()=" + getPrenom() + ", getHabilitations()=" + getHabilitations() + ", getTarifHoraire()="
                + getTarifHoraire() + ", isStatutDispo()=" + isStatutDispo() + ", getNbGardesMois()=" + getNbGardesMois()
                + "]";
    }
  
    // Override equals and hashCode methods for proper comparison and hashing
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ManipulateurRadio other = (ManipulateurRadio) obj;
        return Objects.equals(CIN, other.CIN);
    }


    @Override
    public int hashCode() {
        return Objects.hash(CIN); 
  
    }
   
    
    

}
