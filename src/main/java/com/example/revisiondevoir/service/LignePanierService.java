package com.example.revisiondevoir.service;

import com.example.revisiondevoir.Repositorie.ILignePanierDAO;
import com.example.revisiondevoir.Repositorie.IPanierDAO;
import com.example.revisiondevoir.model.LignePanier;
import com.example.revisiondevoir.model.Panier;

import java.util.List;

public class LignePanierService {
    private final ILignePanierDAO dao;

    public LignePanierService(ILignePanierDAO dao) {this.dao = dao;}
    public void ajout(LignePanier cat){
        dao.save(cat);
    }
    public List<LignePanier> lister(){
        return dao.getAll();
    }
}
