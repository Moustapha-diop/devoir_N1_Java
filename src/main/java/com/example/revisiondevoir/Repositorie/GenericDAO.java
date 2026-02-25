package com.example.revisiondevoir.Repositorie;

import java.util.List;

public interface GenericDAO<T> {
    public void save(T entite);
    public void update(T entite);
    public void delete(T entite);
    public List<T> getAll();
}
