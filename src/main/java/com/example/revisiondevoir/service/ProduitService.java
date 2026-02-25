package com.example.revisiondevoir.service;

import com.example.revisiondevoir.Repositorie.IProduitDAO;
import com.example.revisiondevoir.model.Produit;

import java.util.List;

public class ProduitService {
    private final IProduitDAO dao;

    public ProduitService(IProduitDAO dao) {this.dao = dao;}
    public void ajout(Produit cat){
        dao.save(cat);
    }
    public List<Produit> lister(){
        return dao.getAll();
    }
}
