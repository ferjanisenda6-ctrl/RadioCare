package Entity;
import Entity.enums.TypeJustificatif;
import java.time.LocalDate;
public class JustificatifEquipement {
    private String id;
    private String ID_Equipement;
    private TypeJustificatif typeJustificatif;
    private String reference; //saisie textuelle normée
    private String description;//detail textuel de la piece remplacee
    private LocalDate dateSaisie;
    private double montant;// si  une simple piece justificative,>s'il'une facture de piece de rechange
    public JustificatifEquipement(String id, String iD_Equipement, TypeJustificatif typeJustificatif, String reference,
            String description, LocalDate dateSaisie, double montant) {
        this.id = id;
        ID_Equipement = iD_Equipement;
        this.typeJustificatif = typeJustificatif;
        this.reference = reference;
        this.description = description;
        this.dateSaisie = dateSaisie;
        this.montant = montant;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getID_Equipement() {
        return ID_Equipement;
    }
    public void setID_Equipement(String iD_Equipement) {
        ID_Equipement = iD_Equipement;
    }
    public TypeJustificatif getTypeJustificatif() {
        return typeJustificatif;
    }
    public void setTypeJustificatif(TypeJustificatif typeJustificatif) {
        this.typeJustificatif = typeJustificatif;
    }
    public String getReference() {
        return reference;
    }
    public void setReference(String reference) {
        this.reference = reference;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public LocalDate getDateSaisie() {
        return dateSaisie;
    }
    public void setDateSaisie(LocalDate dateSaisie) {
        this.dateSaisie = dateSaisie;
    }
    public double getMontant() {
        return montant;
    }
    public void setMontant(double montant) {
        this.montant = montant;
    }
    @Override
    public String toString() {
        return "JustificatifEquipement [id=" + id + ", ID_Equipement=" + ID_Equipement + ", typeJustificatif="
                + typeJustificatif + ", reference=" + reference + ", description=" + description + ", dateSaisie="
                + dateSaisie + ", montant=" + montant + "]";
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
       JustificatifEquipement other = (JustificatifEquipement) obj;
        return this.id.equals(other.id);
    
    }
   
    @Override
    public int hashCode() {
        return id.hashCode();
    }
    
    
}
