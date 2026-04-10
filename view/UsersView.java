package view;

import dao.UserDAO;
import javafx.collections.*;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import model.User;

public class UsersView {

    public static VBox getView() {

        UserDAO dao = new UserDAO();

        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);

        VBox card = new VBox(10);
        card.getStyleClass().add("card");

        Label title = new Label("Users");
        title.getStyleClass().add("title");

        TextField username = new TextField();
        username.setPromptText("Email");

        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        TextField name = new TextField();
        name.setPromptText("Name");

        TextField gender = new TextField();
        gender.setPromptText("Gender");

        TextField address = new TextField();
        address.setPromptText("Address");

        TextField age = new TextField();
        age.setPromptText("Age");

        Label errorLabel = new Label();
        errorLabel.getStyleClass().add("error-label");

        Button add = new Button("Add User");
        add.getStyleClass().add("primary-btn");

        TableView<User> table = new TableView<>();

        TableColumn<User, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<User, String> usernameCol = new TableColumn<>("Username");
        usernameCol.setCellValueFactory(new PropertyValueFactory<>("username"));

        TableColumn<User, String> passwordCol = new TableColumn<>("Password");
        passwordCol.setCellValueFactory(new PropertyValueFactory<>("password"));

        TableColumn<User, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<User, String> genderCol = new TableColumn<>("Gender");
        genderCol.setCellValueFactory(new PropertyValueFactory<>("gender"));

        TableColumn<User, String> addressCol = new TableColumn<>("Address");
        addressCol.setCellValueFactory(new PropertyValueFactory<>("address"));

        TableColumn<User, Integer> ageCol = new TableColumn<>("Age");
        ageCol.setCellValueFactory(new PropertyValueFactory<>("age"));

        table.getColumns().addAll(
                idCol, usernameCol, passwordCol, nameCol, genderCol, addressCol, ageCol
        );

        ObservableList<User> data = FXCollections.observableArrayList(dao.getAllUsers());
        table.setItems(data);

        // Event: Add User
        add.setOnAction(e -> {
            errorLabel.setText(""); // clear previous errors

            String uname = username.getText().trim();
            String pwd = password.getText().trim();
            String nm = name.getText().trim();
            String gdr = gender.getText().trim();
            String addr = address.getText().trim();
            String agestr = age.getText().trim();

            // Basic validation
            if (uname.isEmpty() || pwd.isEmpty() || nm.isEmpty() || gdr.isEmpty() || addr.isEmpty() || agestr.isEmpty()) {
                errorLabel.setText("All fields are required.");
                return;
            }

            if (!nm.matches("[a-zA-Z ]+")) {
                errorLabel.setText("Name must contain only letters.");
                return;
            }

            if (!uname.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$")) {
                errorLabel.setText("Invalid email format.");
                return;
            }

            if (!agestr.matches("\\d+")) {
                errorLabel.setText("Age must be a number.");
                return;
            }

            int ageInt = Integer.parseInt(agestr);

            if (pwd.length() < 6) {
                errorLabel.setText("Password must be at least 6 characters.");
                return;
            }

            try {
                User u = new User(uname, pwd, nm, gdr, addr, ageInt);
                dao.addUser(u);
                data.setAll(dao.getAllUsers()); // refresh table

                // Clear fields after success
                username.clear();
                password.clear();
                name.clear();
                gender.clear();
                address.clear();
                age.clear();

            } catch (Exception ex) {
                ex.printStackTrace();
                errorLabel.setText("Error adding user.");
            }
        });

        card.getChildren().addAll(
                title,
                name, username, password, gender, address, age,
                add,
                errorLabel,
                table
        );

        root.getChildren().add(card);
        return root;
    }
}