package com.example.revisiondevoir.service;

import com.example.revisiondevoir.Repositorie.IPanierDAO;
import com.example.revisiondevoir.Repositorie.IProduitDAO;
import com.example.revisiondevoir.model.Panier;
import com.example.revisiondevoir.model.Produit;

import java.util.List;

public class PanierService {
    private final IPanierDAO dao;

    public PanierService(IPanierDAO dao) {this.dao = dao;}
    public void ajout(Panier cat){
        dao.save(cat);
    }
    public List<Panier> lister(){
        return dao.getAll();
    }
}
