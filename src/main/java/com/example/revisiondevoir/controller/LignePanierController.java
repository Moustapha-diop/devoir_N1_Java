package com.example.revisiondevoir.controller;

import com.example.revisiondevoir.Repositorie.ILignePanierDAO;
import com.example.revisiondevoir.Repositorie.implementtion.LignePanierDAOImple;
import com.example.revisiondevoir.model.LignePanier;
import com.example.revisiondevoir.model.Panier;
import com.example.revisiondevoir.model.Produit;
import com.example.revisiondevoir.service.LignePanierService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class LignePanierController {

    @FXML
    private ComboBox panier;
    @FXML
    private ComboBox produit;
    @FXML
    private TableColumn<LignePanier,Integer> colId;
    @FXML
    private TableColumn<LignePanier,String> colPanier;
    @FXML
    private TableColumn<LignePanier, String> colProduit;




    @FXML
    private TableView<LignePanier> tableLignepanier;

    @FXML
    private ObservableList<LignePanier> lignepaniers;
    private ILignePanierDAO lipan = new LignePanierDAOImple();
    private final LignePanierService lignepanierService  = new LignePanierService(lipan);

    @FXML
    protected void addPanier(){
        LignePanier c = new LignePanier();
       c.setPanier((Panier) panier.getValue());
        c.setProduit((Produit) produit.getValue());

        lignepanierService.ajout(c);
    }



    @FXML
    private void initialize(){
        //Ajout des données
        if(colId== null)
            return;

        //lier les collones
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
//        colPanier.setCellValueFactory(new PropertyValueFactory<>("produit_id"));
//        colProduit.setCellValueFactory(new PropertyValueFactory<>("Panier_id"));
        colPanier.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getPanier().getNomComplet()));
        colProduit.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getProduit().getLibelle()));
        chargerTableau();

    }

    private void chargerTableau() {
        lignepaniers = FXCollections.observableArrayList(lignepanierService.lister());
        tableLignepanier.setItems(lignepaniers);
    }


}
