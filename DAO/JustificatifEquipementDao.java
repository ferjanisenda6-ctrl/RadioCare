package DAO;

import Entity.enums.TypeJustificatif;
import Entity.JustificatifEquipement;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JustificatifEquipementDao implements GenericDao<JustificatifEquipement> {
    private final Path fichier=Paths.get("Data/justificatifEquipement.json");
    private final Gson gson=GsonUtil.creerGson();
    public JustificatifEquipementDao(){
        initialiserFichier();
    }
    public void initialiserFichier(){
        try{
            if(fichier.getParent()!=null){
                Files.createDirectories(fichier.getParent());

            }if(!Files.exists(fichier)){
                Files.writeString(fichier,"[]",StandardCharsets.UTF_8);
            }
        }catch(IOException e){
            throw new RuntimeException("erreur lors de l'initialisation de "+fichier,e);
        }
    }
    private List<JustificatifEquipement> lireFichier(){
        try(Reader reader=Files.newBufferedReader(fichier,StandardCharsets.UTF_8)){
            JustificatifEquipement[] tableau=gson.fromJson(reader,JustificatifEquipement[].class);
            if(tableau==null){
                return new ArrayList<>();

            }
            return new ArrayList<>(Arrays.asList(tableau));
        }catch(JsonSyntaxException | IOException e){
            List<JustificatifEquipement> listeVide=new ArrayList<>();
            ecrireFichier(listeVide);
            return listeVide;
        }

    }
    private void ecrireFichier(List<JustificatifEquipement> justificatifs){
        try(Writer writer=Files.newBufferedWriter(fichier, StandardCharsets.UTF_8)){
            gson.toJson(justificatifs,writer);
   
        }catch(IOException e){
            throw new RuntimeException("Erreur lors de l'ecriture dans "+fichier,e);
        }
    }
    @Override
    public void save(JustificatifEquipement justificatif) {
        if (justificatif == null) {
            return;
        }
        List<JustificatifEquipement> justificatifs = lireFichier();
        justificatifs.add(justificatif);
        ecrireFichier(justificatifs);
    }

    @Override
    public List<JustificatifEquipement> findAll() {
        return lireFichier();
    }

    @Override
    public JustificatifEquipement findById(String id) {
        if (id == null) {
            return null;
        }
        for (JustificatifEquipement j : lireFichier()) {
            if (id.equals(j.getId())) {
                return j;
            }
        }
        return null;
    }

    @Override
    public void update(JustificatifEquipement justificatif) {
        if (justificatif == null || justificatif.getId() == null) {
            return;
        }
        List<JustificatifEquipement> justificatifs = lireFichier();
        for (int i = 0; i < justificatifs.size(); i++) {
            if (justificatif.getId().equals(justificatifs.get(i).getId())) {
                justificatifs.set(i, justificatif);
                ecrireFichier(justificatifs);
                return;
            }
        }
    }

    @Override
    public boolean delete(String id) {
        if (id == null) {
            return false;
        }
        List<JustificatifEquipement> justificatifs = lireFichier();
        for (int i = 0; i < justificatifs.size(); i++) {
            if (id.equals(justificatifs.get(i).getId())) {
                justificatifs.remove(i);
                ecrireFichier(justificatifs);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean existsById(String id) {
        return findById(id) != null;
    }

    // --- Methodes specifiques F2 ---

    public List<JustificatifEquipement> findByEquipement(String idEquipement) {
        List<JustificatifEquipement> resultat = new ArrayList<>();
        if (idEquipement == null) {
            return resultat;
        }
        for (JustificatifEquipement j : lireFichier()) {
            if (idEquipement.equals(j.getID_Equipement())) {
                resultat.add(j);
            }
        }
        return resultat;
    }

    public List<JustificatifEquipement> findByType(TypeJustificatif type) {
        List<JustificatifEquipement> resultat = new ArrayList<>();
        if (type == null) {
            return resultat;
        }
        for (JustificatifEquipement j : lireFichier()) {
            if (j.getTypeJustificatif() == type) {
                resultat.add(j);
            }
        }
        return resultat;
    }



}
