
package libraryapp;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class MainScene {

    private Library library;

    private TextArea displayArea = new TextArea();
    private Label statusLabel = new Label();

    private RadioButton magazineRadio = new RadioButton("Magazine");
    private RadioButton dvdRadio = new RadioButton("DVD");
    private RadioButton ebookRadio = new RadioButton("EBook");
    private RadioButton audioBookRadio = new RadioButton("AudioBook");

    private TextField idField = new TextField();
    private TextField titleField = new TextField();
    private TextField yearField = new TextField();
    private TextField extra1Field = new TextField();
    private TextField extra2Field = new TextField();

    private Label extra1Label = new Label("Issue Number:");
    private Label extra2Label = new Label("Publisher:");

    public MainScene(Library library) {
        this.library = library;
    }

    public VBox createAddForm() {

        ToggleGroup group = new ToggleGroup();

        magazineRadio.setToggleGroup(group);
        dvdRadio.setToggleGroup(group);
        ebookRadio.setToggleGroup(group);
        audioBookRadio.setToggleGroup(group);
        magazineRadio.setSelected(true);

        magazineRadio.setOnAction(e ->
                setLabels("Issue Number:", "Publisher:"));
        dvdRadio.setOnAction(e ->
                setLabels("Duration (min):", "Director:"));
        ebookRadio.setOnAction(e ->
                setLabels("File Format:", "File Size (MB):"));
        audioBookRadio.setOnAction(e ->
                setLabels("Narrator:", "Duration (min):"));

        HBox types = new HBox(10, new Label("Type:"),
                magazineRadio, dvdRadio, ebookRadio, audioBookRadio);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.addRow(0, new Label("ID:"), idField);
        grid.addRow(1, new Label("Title:"), titleField);
        grid.addRow(2, new Label("Year:"), yearField);
        grid.addRow(3, extra1Label, extra1Field);
        grid.addRow(4, extra2Label, extra2Field);

        displayArea.setEditable(false);
        displayArea.setPrefHeight(150);
        refreshItems();

        VBox form = new VBox(12, types, grid,
                button("Add", () -> addItem()),
                statusLabel, displayArea,
                createMemberSection(),
                createCompareSection(),
                createLoanSection(),
                createRoomSection(),
                new HBox(10,
                        button("Statistics", () ->
                                new StatisticsWindow(library).show()),
                        button("Contact Librarian", () ->
                                contactLibrarian())));

        form.setPadding(new Insets(15));
        return form;
    }

    private Button button(String name, Runnable action) {
        Button button = new Button(name);
        button.setOnAction(e -> action.run());
        return button;
    }

    private TextField field(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        return field;
    }

    private void setLabels(String first, String second) {
        extra1Label.setText(first);
        extra2Label.setText(second);
    }

    private int positiveNumber(String text) {
        int number = Integer.parseInt(text.trim());

        if (number <= 0)
            throw new IllegalArgumentException(
                    "Numbers must be greater than zero.");

        return number;
    }

    private void refreshItems() {
        displayArea.clear();

        for (LibraryItem item : library.getItems()) {
            displayArea.appendText(item + "\n");
        }
    }

    private void addItem() {
        String title = titleField.getText().trim();
        String extra1 = extra1Field.getText().trim();
        String extra2 = extra2Field.getText().trim();

        try {
            if (idField.getText().trim().isEmpty()
                    || yearField.getText().trim().isEmpty()
                    || title.isEmpty() || extra1.isEmpty()
                    || extra2.isEmpty())
                throw new IllegalArgumentException(
                        "Please fill in all fields.");

            int id = positiveNumber(idField.getText());
            int year = positiveNumber(yearField.getText());

            LibraryItem item;

            if (magazineRadio.isSelected()) {
                item = new Magazine(id, title, year,
                        positiveNumber(extra1), extra2);

            } else if (dvdRadio.isSelected()) {
                item = new DVD(id, title, year,
                        positiveNumber(extra1), extra2);

            } else if (ebookRadio.isSelected()) {
                double size = Double.parseDouble(extra2);

                if (!Double.isFinite(size) || size <= 0)
                    throw new IllegalArgumentException(
                            "File size must be positive.");

                item = new EBook(id, title, year, extra1, size);

            } else {
                item = new AudioBook(id, title, year,
                        extra1, positiveNumber(extra2));
            }

            if (!library.addItem(item))
                throw new IllegalArgumentException("Item already exists.");

            refreshItems();
            statusLabel.setStyle("-fx-text-fill: green;");
            statusLabel.setText("Item added successfully.");

            idField.clear();
            titleField.clear();
            yearField.clear();
            extra1Field.clear();
            extra2Field.clear();

        } catch (IllegalArgumentException e) {
            showError(statusLabel, e);
        }
    }

    private VBox createMemberSection() {
        TextField id = field("Enter Member ID");
        Label result = new Label();

        Button search = button("Search", () -> {
            Member member = library.findMemberById(id.getText().trim());

            result.setText(member == null
                    ? "Member not found." : member.toString());
        });

        Button delete = button("Delete", () -> {
            try {
                result.setText(library.removeMember(id.getText().trim())
                        ? "Member deleted successfully."
                        : "Member not found.");
            } catch (IllegalArgumentException e) {
                result.setText(e.getMessage());
            }
        });

        return new VBox(10, new Label("Member Management"),
                id, new HBox(10, search, delete), result);
    }

    private VBox createCompareSection() {
        TextField first = field("Enter First Item ID");
        TextField second = field("Enter Second Item ID");
        Label result = new Label();

        Button compare = button("Compare", () -> {
            try {
                LibraryItem a = library.findItemById(
                        positiveNumber(first.getText()));
                LibraryItem b = library.findItemById(
                        positiveNumber(second.getText()));

                if (a == null || b == null)
                    throw new IllegalArgumentException(
                            "One or both items were not found.");

                result.setStyle("-fx-text-fill: green;");
                result.setText(library.compareItems(a, b)
                        ? "The items are equal."
                        : "The items are different.");

            } catch (IllegalArgumentException e) {
                showError(result, e);
            }
        });

        return new VBox(10, new Label("Compare Library Items"),
                first, second, compare, result);
    }

    private VBox createLoanSection() {
        TextField member = field("Enter Member ID");
        TextField item = field("Enter Item ID");
        Label result = new Label();

        Button borrow = button("Borrow", () ->
                handleLoan(member, item, result, true));

        Button release = button("Return", () ->
                handleLoan(member, item, result, false));

        return new VBox(10, new Label("Loan Management"),
                member, item, new HBox(10, borrow, release), result);
    }

    private void handleLoan(TextField member, TextField item,
                            Label result, boolean borrow) {
        try {
            String id = member.getText().trim();
            int itemId = positiveNumber(item.getText());

            if (borrow) {
                result.setText(library.borrowItem(id, itemId).toString());
            } else {
                result.setText(library.returnItem(id, itemId)
                        ? "Item returned successfully."
                        : "Active loan not found.");
            }

            result.setStyle("-fx-text-fill: green;");
            refreshItems();

        } catch (IllegalArgumentException e) {
            showError(result, e);
        }
    }

    private VBox createRoomSection() {
        TextField member = field("Enter Member ID");

        ComboBox<QuietRoom> rooms = new ComboBox<>();
        rooms.getItems().addAll(library.getRooms());
        rooms.setPromptText("Select Room");

        Label result = new Label();

        Button book = button("Book Room", () ->
                handleRoom(member, rooms, result, true));

        Button release = button("Release Room", () ->
                handleRoom(member, rooms, result, false));

        return new VBox(10, new Label("Quiet Room Management"),
                member, rooms, new HBox(10, book, release), result);
    }

    private void handleRoom(TextField member,
                            ComboBox<QuietRoom> rooms,
                            Label result, boolean book) {
        try {
            library.manageRoom(rooms.getValue(),
                    member.getText().trim(), book);

            rooms.getSelectionModel().clearSelection();
            rooms.getItems().setAll(library.getRooms());

            result.setStyle("-fx-text-fill: green;");
            result.setText(book ? "Room booked successfully."
                    : "Room released successfully.");

        } catch (IllegalArgumentException e) {
            showError(result, e);
        }
    }

    private void contactLibrarian() {
        Librarian librarian = new Librarian(
                "Library Staff", "L101",
                "library@example.com", "0500000000",
                "Library Services");

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Contact Librarian");
        alert.setHeaderText("Librarian Information");
        alert.setContentText(librarian.toString());
        alert.showAndWait();
    }

    private void showError(Label label, IllegalArgumentException e) {
        label.setStyle("-fx-text-fill: red;");
        label.setText(e instanceof NumberFormatException
                ? "Please enter valid numbers." : e.getMessage());
    }
}
