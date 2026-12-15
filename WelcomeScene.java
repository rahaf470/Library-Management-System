package libraryapp;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;

public class WelcomeScene {

    public static void show(Stage stage, Library library) {

        Label title = new Label("Welcome to the Library");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Button startBtn = new Button("Start");
        startBtn.setPrefWidth(120);
        startBtn.setStyle("-fx-font-size: 16px;");

        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f4f6f8;");

        URL url = WelcomeScene.class.getResource("/library.png");

        if (url != null) {
            ImageView iv = new ImageView(new Image(url.toExternalForm()));
            iv.setFitWidth(200);
            iv.setPreserveRatio(true);
            root.getChildren().add(iv);
        }

        root.getChildren().addAll(title, startBtn);

        startBtn.setOnAction(e -> {

            MainScene mainScene = new MainScene(library);

            ScrollPane scrollPane = new ScrollPane(
                    mainScene.createAddForm());

            scrollPane.setFitToWidth(true);

            stage.setScene(new Scene(scrollPane, 650, 750));
            stage.setTitle("Library Management System");
        });

        stage.setScene(new Scene(root, 500, 450));
        stage.setTitle("Library System");
        stage.show();
    }
}