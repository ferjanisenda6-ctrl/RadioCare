package Entity;

import java.util.Objects;

import Entity.enums.Specialite;

public class MedecinRadiologue {
    private String ID_Medecin;
    private int CIN;
    private String nom,prenom;
    private Specialite specialite;
    private double TarifPourcentageActe;
    private boolean DispoPlanning;

    // Default constructor
    public MedecinRadiologue() {
    }   

    // Parameterized constructor
    public MedecinRadiologue(String iD_Medecin, int cIN, String nom, String prenom, Specialite specialite,
            double tarifPourcentageActe, boolean dispoPlanning) {
        this.ID_Medecin = iD_Medecin;
        this.CIN = cIN;
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
        this.TarifPourcentageActe = tarifPourcentageActe;
        this.DispoPlanning = dispoPlanning;
    }

    // Getters and Setters
    public String getID_Medecin() {
        return ID_Medecin;
    }
    public void setID_Medecin(String iD_Medecin) {
        this.ID_Medecin = iD_Medecin;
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
    public Specialite getSpecialite() {
        return specialite;
    }
    public void setSpecialite(Specialite specialite) {
        this.specialite = specialite;
    }
    public double getTarifPourcentageActe() {
        return TarifPourcentageActe;
    }
    public void setTarifPourcentageActe(double tarifPourcentageActe) {
        this.TarifPourcentageActe = tarifPourcentageActe;
    }
    public boolean isDispoPlanning() {
        return DispoPlanning;
    }
    public void setDispoPlanning(boolean dispoPlanning) {
        this.DispoPlanning = dispoPlanning;
    }

    @Override
    public int hashCode() {
        return Objects.hash(CIN);
  
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        MedecinRadiologue other = (MedecinRadiologue) obj;
        return Objects.equals(CIN, other.CIN);
    
    }
    
    
    
}












