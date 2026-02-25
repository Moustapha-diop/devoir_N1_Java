package com.example.revisiondevoir.Repositorie;

import com.example.revisiondevoir.model.Produit;

public interface IProduitDAO extends GenericDAO<Produit>{
    Produit findByLibelle(String lib);
}
