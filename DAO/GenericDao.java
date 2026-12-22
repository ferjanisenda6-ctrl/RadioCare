package DAO;

import java.util.List;

public interface GenericDao <T> {
    void save(T objet);

    List<T> findAll();

    T findById(String id);

    void update(T objet);

    void delete(String id);
}
