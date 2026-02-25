package com.example.revisiondevoir;

import com.example.revisiondevoir.utilitaire.Navigation;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class HelloController {
    @FXML
    private StackPane stackPane;
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void afficheAjoutCategorie(){
        Navigation.loadView("produit.fxml",stackPane);
    }
    @FXML
    protected void afficheAjoutPanier(){
        Navigation.loadView("panier.fxml",stackPane);
    }
}