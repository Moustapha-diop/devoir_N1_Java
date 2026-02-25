package com.example.revisiondevoir.Repositorie.implementtion;

import com.example.revisiondevoir.Repositorie.IProduitDAO;
import com.example.revisiondevoir.model.Produit;

public class ProduitDAOimple extends GenericDAOimple<Produit> implements IProduitDAO {
    public ProduitDAOimple(){
        super(Produit.class);
    }
    @Override
    public Produit findByLibelle(String lib) {
        return null;
    }


}
