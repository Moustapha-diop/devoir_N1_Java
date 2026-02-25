package com.example.revisiondevoir.Repositorie.implementtion;

import com.example.revisiondevoir.Repositorie.IPanierDAO;
import com.example.revisiondevoir.model.Panier;
import com.example.revisiondevoir.model.Produit;

public class PanierDAOImple extends GenericDAOimple<Panier> implements IPanierDAO {
    public PanierDAOImple(){
        super(Panier.class);
    }

}
