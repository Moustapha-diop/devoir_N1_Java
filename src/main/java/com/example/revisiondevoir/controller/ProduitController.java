package com.example.revisiondevoir.controller;

import com.example.revisiondevoir.Repositorie.IProduitDAO;
import com.example.revisiondevoir.Repositorie.implementtion.ProduitDAOimple;
import com.example.revisiondevoir.model.Produit;
import com.example.revisiondevoir.service.ProduitService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class ProduitController {
    @FXML
    private TextField libelle;
    @FXML
    private Spinner<Integer> qut;
    @FXML
    private Spinner<Integer> prix;
    @FXML
    private DatePicker datePer;
    @FXML
    private TableColumn<Produit,Integer> colId;

    @FXML
    private TableColumn<Produit,Integer> colPrix;

    @FXML
    private TableColumn<Produit,Integer> colQut;
    @FXML
    private TableColumn<Produit, LocalDate> colpremption;

    @FXML
    private TableColumn<Produit,String> colLib;
    @FXML
    private TableView<Produit> tableproduits;

    @FXML
    private ObservableList<Produit> produits;
    private IProduitDAO iprod = new ProduitDAOimple();
    private final ProduitService produitService  = new ProduitService(iprod);

    @FXML
    protected void addProduit(){
        Produit c = new Produit();
        c.setLibelle(libelle.getText());
        c.setPrix(prix.getValue());
        c.setQuantite(qut.getValue());
        c.setDatePeremtion(datePer.getValue());
        produitService.ajout(c);
    }



    @FXML
    private void initialize(){
        //Ajout des données
        if(colId== null)
            return;
        qut.setEditable(true);
        prix.setEditable(true);
        qut.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 1000, 1));
        prix.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 1000000, 0));

        //lier les collones
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colLib.setCellValueFactory(new PropertyValueFactory<>("libelle"));
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prix"));
        colQut.setCellValueFactory(new PropertyValueFactory<>("quantite"));
        colpremption.setCellValueFactory(new PropertyValueFactory<>("datePeremtion"));

        chargerTableau();

    }

    private void chargerTableau() {
        produits = FXCollections.observableArrayList(produitService.lister());
        tableproduits.setItems(produits);
    }


}
