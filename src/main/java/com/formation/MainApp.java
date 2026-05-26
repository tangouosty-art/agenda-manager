package com.formation;

import com.formation.dao.CategoryDAO;
import com.formation.dao.EventDAO;
import com.formation.model.Category;
import com.formation.model.Event;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("📅 Agenda Manager");
        stage.setWidth(1000);
        stage.setHeight(700);

        BorderPane root = new BorderPane();
        root.setStyle("-fx-padding: 10;");

        // TOP
        Label titleLabel = new Label("📅 GESTION D'AGENDA");
        titleLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");
        root.setTop(titleLabel);

        // CENTER - Two columns
        HBox center = new HBox(10);

        // Left - Categories
        VBox leftPanel = new VBox(10);
        leftPanel.setPrefWidth(300);
        leftPanel.setStyle("-fx-border-color: #ccc; -fx-padding: 10;");
        Label catLabel = new Label("📂 Catégories");
        catLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");
        ObservableList<String> categories = FXCollections.observableArrayList();
        for (Category c : CategoryDAO.getAllCategories()) {
            categories.add(c.getNom());
        }
        ListView<String> catList = new ListView<>(categories);
        leftPanel.getChildren().addAll(catLabel, catList);

        // Right - Events
        VBox rightPanel = new VBox(10);
        rightPanel.setPrefWidth(650);
        rightPanel.setStyle("-fx-border-color: #ccc; -fx-padding: 10;");
        Label evtLabel = new Label("📋 Événements");
        evtLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");
        ObservableList<String> events = FXCollections.observableArrayList();
        for (Event e : EventDAO.getAllEvents()) {
            events.add(e.getTitre() + " (" + e.getDateDebut() + ")");
        }
        ListView<String> evtList = new ListView<>(events);
        rightPanel.getChildren().addAll(evtLabel, evtList);

        center.getChildren().addAll(leftPanel, rightPanel);
        root.setCenter(center);

        // BOTTOM
        HBox bottom = new HBox(10);
        bottom.setPadding(new Insets(10));
        Button refreshBtn = new Button("🔄 Rafraîchir");
        Button exitBtn = new Button("❌ Quitter");
        exitBtn.setOnAction(e -> System.exit(0));
        bottom.getChildren().addAll(refreshBtn, exitBtn);
        root.setBottom(bottom);

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();

        System.out.println("✅ Application démarrée avec " + categories.size() + " catégories et " + events.size() + " événements");
    }

    public static void main(String[] args) {
        System.out.println("🚀 Lancement de l'application...");
        launch(args);
    }
}
