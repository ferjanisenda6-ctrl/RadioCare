package DAO;

import java.util.List;

public interface GenericDao <T> {
    void save(T objet);
    List<T> findAll();
    T findById(String id);
    void update(T objet);
    boolean delete(String id);
    boolean existsById(String id);
}
