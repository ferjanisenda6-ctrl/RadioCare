package DAO;


import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;


import Entity.ManipulateurRadio;
import Entity.enums.Habilitations;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class ManipulateurDao implements GenericDao<ManipulateurRadio> {
    
    private final Path fichier = Paths.get("data/manipulateur.json");//le chemin du fichier json
    private final Gson gson = GsonUtil.creerGson();//on va creer un json personalisee   

    // Constructeur 
    public ManipulateurDao() {
        initialiserFichier();
    }


    private void initialiserFichier(){
        try{
            if(fichier.getParent()!=null){
                Files.createDirectories(fichier.getParent());
            }
            if (!Files.exists(fichier)){
                Files.writeString(fichier, "[]", StandardCharsets.UTF_8);
            }
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors de l'initialisation de " + fichier, e);
        }
    }

    private List<ManipulateurRadio> lireFichier(){
        try (Reader reader =Files.newBufferedReader(fichier, StandardCharsets.UTF_8)){
            ManipulateurRadio[] tableau = gson.fromJson(reader,ManipulateurRadio[].class);
            if (tableau == null){
                return new ArrayList<>();
            }
            return new ArrayList<>(Arrays.asList(tableau));
        } catch (JsonSyntaxException | IOException e) {
            System.err.println("Erreur lors de la lecture du fichier " + fichier + " : " + e.getMessage());
            List<ManipulateurRadio> listeVide = new ArrayList<>();
            ecrireFichier(listeVide);
            return listeVide;
        }
    }

    private void ecrireFichier(List<ManipulateurRadio> manipulateurRadios){
        try(Writer writer=Files.newBufferedWriter(fichier, StandardCharsets.UTF_8)){
            gson.toJson(manipulateurRadios,writer);
   
        }catch(IOException e){
            throw new RuntimeException("Erreur lors de l'ecriture dans "+fichier,e);
        }
    }

    //CRUD operations for ManipulateurRadio can be added here, similar to PatientDao and MedecinDao
    @Override 
    public List<ManipulateurRadio> findAll() {
        return lireFichier();
    }
// Methods to find a ManipulateurRadio 
    @Override 
    public ManipulateurRadio findById(String id){
        if (id== null){
            return null;
        }
        for (ManipulateurRadio m: lireFichier()){
            if (id.equals(m.getID_manip())){
                return m;
            }
        }
        return null;
    }

    public ManipulateurRadio findByCIN(String cin){
        if (cin== null){
            return null;
        }
        for (ManipulateurRadio m: lireFichier()){
            if (cin.equals(String.valueOf(m.getCIN()))){
                return m;
            }
        }
        return null;
    }

    public List<ManipulateurRadio> findByHabilitations(List<Habilitations> habilitations){
        if (habilitations== null){
            return null;
        }
        List<ManipulateurRadio> result = new ArrayList<>();
        for (ManipulateurRadio m: lireFichier()){
            if (habilitations.equals(m.getHabilitations())){
                result.add(m);
            }
        }
        return result;
        
    }

    public List<ManipulateurRadio> findByStatus(boolean status){
        List<ManipulateurRadio> result = new ArrayList<>();
        for (ManipulateurRadio m: lireFichier()){
            if (status == m.isStatutDispo()){
                result.add(m);
            }
        }
        return result;
    }

    //***********
    @Override 
    public boolean existsById(String id){
        return findById(id) != null;
    }
    @Override 
    public void save(ManipulateurRadio manipulateur){
        List<ManipulateurRadio> listeManip = lireFichier();
        for(ManipulateurRadio m: listeManip){
            if (manipulateur.getID_manip().equals(m.getID_manip())){
                throw new RuntimeException("Manipulateur avec l'ID " + manipulateur.getID_manip() + " existe dejà.");
            }
        }
        listeManip.add(manipulateur);
        ecrireFichier(listeManip);
    }
    @Override 
    public void update(ManipulateurRadio manipulateur){
        List<ManipulateurRadio> listeManip = lireFichier();
        for (int i = 0; i < listeManip.size(); i++){
            if (listeManip.get(i).getID_manip().equals(manipulateur.getID_manip())){//get(i) pour obtenir le manipulateur à l'index i 
                listeManip.set(i, manipulateur);
                ecrireFichier(listeManip);
                return;
            }
        }
        throw new RuntimeException("Manipulateur avec l'ID " + manipulateur.getID_manip() + " n'existe pas.");
    }
    @Override 
    public boolean delete(String id){
        List<ManipulateurRadio> manipulateurRadios=lireFichier();
        boolean supprime =false;
        for(int i=0;i<manipulateurRadios.size();i++){
            if(manipulateurRadios.get(i).getID_manip().equals(id)){
                manipulateurRadios.remove(i);
                supprime=true;
                break;
            }
        }
        if(supprime){
            ecrireFichier(manipulateurRadios);
        }
        return supprime;
    }

    // Methode pour compter le nombre de manipulateurs dans le fichier JSON
    public long count(){
        return lireFichier().size();
    }   

}

