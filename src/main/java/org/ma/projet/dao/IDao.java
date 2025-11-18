package org.ma.projet.dao;

import java.util.List;

public interface IDao<T> {
    boolean create(T t);
    boolean update(T t);
    boolean delete(T t);
    T findById(long id);
    List<T> findAll();
}
