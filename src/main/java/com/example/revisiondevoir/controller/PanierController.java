package com.example.revisiondevoir.controller;

import com.example.revisiondevoir.Repositorie.IPanierDAO;
import com.example.revisiondevoir.Repositorie.IProduitDAO;
import com.example.revisiondevoir.Repositorie.implementtion.PanierDAOImple;
import com.example.revisiondevoir.Repositorie.implementtion.ProduitDAOimple;
import com.example.revisiondevoir.model.Panier;
import com.example.revisiondevoir.model.Produit;
import com.example.revisiondevoir.service.PanierService;
import com.example.revisiondevoir.service.ProduitService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class PanierController {
    @FXML
    private TextField nom;
    @FXML
    private DatePicker dateCre;
    @FXML
    private TableColumn<Panier,Integer> colId;
    @FXML
    private TableColumn<Panier,String> colNom;


    @FXML
    private TableColumn<Panier, LocalDate> colCreation;

    @FXML
    private TableView<Panier> tablepanier;

    @FXML
    private ObservableList<Panier> paniers;
    private IPanierDAO ipan = new PanierDAOImple();
    private final PanierService panierService  = new PanierService(ipan);

    @FXML
    protected void addPanier(){
        Panier c = new Panier();
        c.setNomComplet(nom.getText());
        c.setDateCreation(LocalDate.now());

        panierService.ajout(c);
    }



    @FXML
    private void initialize(){
        //Ajout des données
        if(colId== null)
            return;

        //lier les collones
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nomComplet"));
        colCreation.setCellValueFactory(new PropertyValueFactory<>("dateCreation"));

        chargerTableau();

    }

    private void chargerTableau() {
        paniers = FXCollections.observableArrayList(panierService.lister());
        tablepanier.setItems(paniers);
    }
}
