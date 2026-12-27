package Entity;

import Entity.enums.StatutEquip;
import Entity.enums.Type;

public class EquipementImagerieEntity {
    private String ID_Equipement;
    private Type type;
    private String Marque;
    private int Heurescumulees;
    private StatutEquip status;

    public EquipementImagerieEntity(String iD_Equipement, Type type, String marque, int heurescumulees,StatutEquip status) {
        ID_Equipement = iD_Equipement;
        this.type = type;
        Marque = marque;
        Heurescumulees = heurescumulees;
        this.status = status;
    }
    public String getID_Equipement() {
        return ID_Equipement;
    }
    public void setID_Equipement(String iD_Equipement) {
        ID_Equipement = iD_Equipement;
    }
    public Type getType() {
        return type;
    }
    public void setType(Type type) {
        this.type = type;
    }
    public String getMarque() {
        return Marque;
    }
    public void setMarque(String marque) {
        Marque = marque;
    }
    public int getHeurescumulees() {
        return Heurescumulees;
    }
    public void setHeurescumulees(int heurescumulees) {
        Heurescumulees = heurescumulees;
    }
    public StatutEquip getStatus() {
        return status;
    }
    public void setStatus(StatutEquip status) {
        this.status = status;
    }

}