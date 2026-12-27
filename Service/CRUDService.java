package Service;

import java.util.List;

import Service.ExceptionsServices.ValidationException;
import Service.ExceptionsServices.ConflitException;
import Service.ExceptionsServices.EntiteIntrouvableException;

public interface CRUDService<T>{
    void ajouter(T entite) throws ValidationException,ConflitException, EntiteIntrouvableException;
    void modifier(String id,T entite) throws EntiteIntrouvableException,ValidationException,ConflitException;
    void supprimer(String id) throws ValidationException,EntiteIntrouvableException;
    T rechercher(String id) throws EntiteIntrouvableException, ValidationException;
    List<T> lister();
}
