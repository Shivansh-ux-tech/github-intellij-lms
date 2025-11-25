import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import library.*;

public class Main extends Application {

    LibraryManager manager = new LibraryManager();

    @Override
    public void start(Stage stage) {

        manager.addBook(new Book("B1", "Java Programming"));
        manager.addBook(new Book("B2", "Data Structures"));
        manager.addBook(new Book("B3", "Operating Systems"));

        VBox root = new VBox(15);
        root.setPadding(new Insets(15));

        Label label1 = new Label("Issue a Book");
        TextField bookIdField = new TextField();
        bookIdField.setPromptText("Enter Book ID");
        TextField studentField = new TextField();
        studentField.setPromptText("Issued To");

        Button issueBtn = new Button("Issue");
        Label issueStatus = new Label();

        issueBtn.setOnAction(e -> {
            String msg = manager.issueBook(bookIdField.getText(), studentField.getText());
            issueStatus.setText(msg);
        });

        Label label2 = new Label("Return a Book");
        TextField returnField = new TextField();
        returnField.setPromptText("Enter Book ID");

        Button returnBtn = new Button("Return");
        Label returnStatus = new Label();

        returnBtn.setOnAction(e -> {
            String msg = manager.returnBook(returnField.getText());
            returnStatus.setText(msg);
        });

        Button showAvailable = new Button("Show Available Books");
        ListView<String> availableList = new ListView<>();

        showAvailable.setOnAction(e -> {
            availableList.getItems().clear();
            for (Book b : manager.getAvailableBooks()) {
                availableList.getItems().add(b.toString());
            }
        });

        Button showIssued = new Button("Show Issued Books");
        ListView<String> issuedList = new ListView<>();

        showIssued.setOnAction(e -> {
            issuedList.getItems().clear();
            for (IssuedBook ib : manager.getIssuedBooks()) {
                issuedList.getItems().add(ib.toString());
            }
        });

        root.getChildren().addAll(
                label1, bookIdField, studentField, issueBtn, issueStatus,
                new Separator(),
                label2, returnField, returnBtn, returnStatus,
                new Separator(),
                showAvailable, availableList,
                showIssued, issuedList
        );

        stage.setScene(new Scene(root, 500, 650));
        stage.setTitle("Library Management System - JavaFX");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
