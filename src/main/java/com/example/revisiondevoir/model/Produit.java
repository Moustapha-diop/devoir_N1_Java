package com.example.revisiondevoir.model;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Data
@Entity
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String libelle;
    private int  quantite;
    private int prix;
    private LocalDate datePeremtion;
    @OneToMany(mappedBy = "panier", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<LignePanier> lignePaniers;
}
