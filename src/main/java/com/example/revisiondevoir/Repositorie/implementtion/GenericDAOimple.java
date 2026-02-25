package com.example.revisiondevoir.Repositorie.implementtion;

import com.example.revisiondevoir.Repositorie.GenericDAO;
import com.example.revisiondevoir.config.FactoryJPA;
import org.hibernate.sql.ordering.antlr.Factory;
import org.w3c.dom.Entity;

import javax.persistence.EntityManager;
import java.util.List;

public class GenericDAOimple<T> implements GenericDAO<T> {
    private Class<T> type;

    public GenericDAOimple(Class<T> type) {
        this.type = type;
    }

    @Override
    public void save(T entite) {
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();
        em.persist(entite);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void update(T entite) {
        EntityManager em=FactoryJPA.getManager();
        em.getTransaction().begin();
        em.merge(entite);
        em.getTransaction().commit();
        em.close();

    }

    @Override
    public void delete(T entite) {
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();
        em.remove(em.merge(entite));
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<T> getAll() {
        EntityManager em = FactoryJPA.getManager();
        List<T> data= em.createQuery("from "+type.getSimpleName(),type).getResultList();
        return data;
    }
}
