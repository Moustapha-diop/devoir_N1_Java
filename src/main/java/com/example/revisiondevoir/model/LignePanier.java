package com.example.revisiondevoir.model;

import lombok.Data;

import javax.persistence.*;
@Data
@Entity
public class LignePanier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "produit_id")
    private Produit produit;
    private int qut;
    @ManyToOne
    @JoinColumn(name = "Panier_id")
    private Panier panier;
}
