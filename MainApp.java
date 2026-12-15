package libraryapp;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {

    private Library library = new Library();

    @Override
    public void start(Stage primaryStage) {
        loadInitialData();
        WelcomeScene.show(primaryStage, library);
    }

    private void loadInitialData() {
        library.loadItems("items.txt");
        library.loadMembers("members.txt");
    }

    public static void main(String[] args) {
        launch(args);
    }
}

