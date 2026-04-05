package com.tirthongo.view;

import com.tirthongo.model.DestinationModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Download {

    public static DestinationModel model;
    public static void setModel(DestinationModel model1){
        model=model1;
    }

    public void showTicketDownloadPage(DestinationModel model) {
    Stage ticketStage = new Stage();
    VBox layout = new VBox(10);
    layout.setPadding(new Insets(20));
    layout.setAlignment(Pos.CENTER);

    Label title = new Label("🎫 Your Travel Ticket");
    title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

    Label destination = new Label("Destination: " + model.getEndDestination());
    Label start = new Label("Starting From: " + model.getStartDestination());
    Label price = new Label("Price per Adult: ₹" + model.getPricePerAdult());

    Button downloadBtn = new Button("🎫 Download Ticket");
    downloadBtn.setPrefWidth(280);
    downloadBtn.setMinHeight(50);
    downloadBtn.setPrefHeight(50);
    downloadBtn.setMaxHeight(50);
    downloadBtn.setStyle("-fx-background-color: linear-gradient(to right, #4facfe, #00f2fe); -fx-text-fill: black; -fx-effect: dropshadow(gaussian, black, 2, 0.5, 1, 1); -fx-font-weight: bold; -fx-font-size: 15px;");
    downloadBtn.setOnAction(e -> {
        // 🔽 PDF generation logic (to be implemented)
        System.out.println("Downloading ticket for: " + model.getEndDestination());
    });

    // 🔙 Back Button
    Button backBtn = new Button("🔙 Back");
    backBtn.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-weight: bold;");
    backBtn.setOnAction(e -> ticketStage.close());

    HBox buttonBox = new HBox(10, downloadBtn, backBtn);
    buttonBox.setAlignment(Pos.CENTER);

    layout.getChildren().addAll(title, destination, start, price, buttonBox);

    Scene scene = new Scene(layout, 400, 300);
    ticketStage.setTitle("Ticket Preview");
    ticketStage.setScene(scene);
    ticketStage.show();
}

    
}
