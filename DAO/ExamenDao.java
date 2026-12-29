package DAO;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import Entity.Examen;

import java.io.IOException;
import java.io.Reader;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class ExamenDao implements GenericDao<Examen> {

    private final Path fichier = Paths.get("data/examen.json");//le chemin du fichier json
    private final Gson gson = GsonUtil.creerGson();//on va creer un json personalisee

    // Constructeur
    public ExamenDao() {
        initialiserFichier();
    }

    // Methode pour initialiser le fichier JSON
    public void initialiserFichier(){
        try{
            if(fichier.getParent()!= null){
                Files.createDirectories(fichier.getParent());
            }
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors de l'initialisation de " + fichier, e);
        }
    }

    // Methode pour lire le fichier JSON et retourner une liste d'examens
    public List<Examen> lireFichier(){
        try (Reader reader = Files.newBufferedReader(fichier, StandardCharsets.UTF_8)){
            Examen[] tableau = gson.fromJson(reader, Examen[].class);
            if (tableau == null){
                return new ArrayList<>();
            }
            return new ArrayList<>(Arrays.asList(tableau));
        } catch (JsonSyntaxException | IOException e) {
            System.err.println("Erreur lors de la lecture du fichier " + fichier + " : " + e.getMessage());
            List<Examen> listeVide = new ArrayList<>();
            ecrireFichier(listeVide);
            return listeVide;
        }
    }

    // Methode pour ecrire une liste d'examens dans le fichier JSON
    public void ecrireFichier(List<Examen> examens){
        try{
            Files.newBufferedWriter(fichier, StandardCharsets.UTF_8);
        }catch (IOException e){
            throw new RuntimeException("Erreur dans l'ecriture du fichier " + fichier,e);
        }
    }


    //LES METHODES CRUD:

    // Methode pour ajouter un examen à la liste et l'ecrire dans le fichier JSON
    @Override 
    public void save(Examen examen) {
        List<Examen> examens = lireFichier();
        examens.add(examen);
        ecrireFichier(examens);
    }

    // Methode pour recuperer tous les examens depuis le fichier JSON
    @Override 
    public List<Examen> findAll() {
        return lireFichier();
    }

    //Methodes pour recuperer un examen 
    @Override 
    public Examen findById(String id){
        for(Examen examen : lireFichier()){
            if(examen.getId().equals(id)){
                return examen;
            }
        }
        return null;
    }

    public Examen findByCodeActe(String codeActe){
        for(Examen examen : lireFichier()){
            if(examen.getCodeActe().equals(codeActe)){
                return examen;
            }
        }
        return null;
    }
    public Examen findByLibelle(String libelle){
        for(Examen examen : lireFichier()){
            if (libelle != null && libelle.equals(examen.getLibelle().toString())){
                return examen;
            }
        }
        return null;
    }

    // Methode pour verifier si un examen existe par son ID
    @Override 
    public boolean existsById(String id){
        return findById(id) != null;
    }

    // Methode pour mettre à jour un examen existant dans le fichier JSON
    @Override 
    public void update(Examen examen) {
        List<Examen> examens = lireFichier();
        for (int i = 0; i < examens.size(); i++) {
            if (examens.get(i).getId().equals(examen.getId())) {//get(i) pour obtenir l'examen à l'index i 
                examens.set(i, examen);
                ecrireFichier(examens);
                return;
            }
        }
        throw new IllegalArgumentException("Aucun examen avec l'ID " + examen.getId() + " trouve pour la mise à jour.");
    }

    // Methode pour supprimer un examen par son ID depuis le fichier JSON
    @Override 
    public boolean delete(String id){
        List<Examen> examens=lireFichier();
        boolean supprime =false;
        for(int i=0;i<examens.size();i++){
            if(examens.get(i).getID_Examen().equals(id)){
                examens.remove(i);
                supprime=true;
                break;
            }
        }
        if(supprime){
            ecrireFichier(examens);
        }
        return supprime;
    }

    // Methode pour compter le nombre d'examens dans le fichier JSON
    public long count() {
        return lireFichier().size();
    }

}
