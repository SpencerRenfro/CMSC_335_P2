package com.example.cmsc335_p2;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void onDrawShapeButtonClick() {
        welcomeText.setText("Drawing Shape!");
    }

    @FXML private ChoiceBox<String> shapeChoice;
    @FXML private ChoiceBox<String> sizeChoice;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Set up listener for shape choice changes
        shapeChoice.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> updateSizes(newValue)
        );

        // Initialize with default sizes (empty until a shape is selected)
        sizeChoice.getItems().clear();
    }

    public void updateSizes(String shape) {
        sizeChoice.getItems().clear();

        if (shape == null) return;

        switch (shape) {
            case "Circle", "Sphere" ->
                    sizeChoice.getItems().addAll("10", "25", "50", "75", "100"); // radius values

            case "Square", "Cube" ->
                    sizeChoice.getItems().addAll("20", "40", "80", "120", "160"); // side lengths

            case "Rectangle", "Triangle" ->
                    sizeChoice.getItems().addAll("20x40", "40x80", "60x120"); // width × height

            case "Cylinder", "Cone" ->
                    sizeChoice.getItems().addAll("r=20,h=40", "r=30,h=60", "r=40,h=80"); // radius & height

            case "Torus" ->
                    sizeChoice.getItems().addAll("R=50,r=10", "R=75,r=15", "R=100,r=20"); // major/minor radius
        }

        // Optional: auto-select first size
        if (!sizeChoice.getItems().isEmpty()) {
            sizeChoice.setValue(sizeChoice.getItems().get(0));
        }
    }


}