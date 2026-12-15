package libraryapp;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class StatisticsWindow extends Stage {

    private Library library;
    private TextArea statsArea;

    public StatisticsWindow(Library library) {
        this.library = library;
        buildUI();
        refreshStats();
    }

    private void buildUI() {

        setTitle("Library Statistics");

        Label titleLabel = new Label("Library Statistics");

        statsArea = new TextArea();
        statsArea.setEditable(false);

        Button refreshButton = new Button("Refresh");
        refreshButton.setOnAction(e -> refreshStats());

        Button closeButton = new Button("Close");
        closeButton.setOnAction(e -> close());

        VBox root = new VBox(10,
                titleLabel,
                statsArea,
                refreshButton,
                closeButton);

        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 400, 350);
        setScene(scene);
    }

    public void refreshStats() {

        statsArea.setText(
                "Items in library: "
                + library.getItems().size() + "\n"

                + "Books created: "
                + Book.getNumberOfObjects() + "\n"

                + "Members created: "
                + Member.getNumberOfObjects() + "\n"

                + "EBooks created: "
                + EBook.getNumberOfObjects() + "\n"

                + "AudioBooks created: "
                + AudioBook.getNumberOfObjects()
        );
    }
}