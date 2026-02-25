package com.example.revisiondevoir.Repositorie.implementtion;

import com.example.revisiondevoir.Repositorie.ILignePanierDAO;
import com.example.revisiondevoir.Repositorie.IProduitDAO;
import com.example.revisiondevoir.model.LignePanier;
import com.example.revisiondevoir.model.Panier;
import com.example.revisiondevoir.model.Produit;

public class LignePanierDAOImple extends GenericDAOimple<LignePanier> implements ILignePanierDAO {
    public LignePanierDAOImple(){
        super(LignePanier.class);
    }
}
