package view;
import controller.LoginController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class LoginView {

    public static void show(Stage stage) {
        LoginController controller = new LoginController();

        // ================= LEFT SIDE (Branding Panel) =================
        VBox left = new VBox(20);
        left.setAlignment(Pos.CENTER);
        left.setPrefWidth(450);
        left.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #0f2027, #203a43, #2c5364);"
        );

        Label appName = new Label("Online Vehicle Rent");
        appName.setStyle(
                "-fx-font-size: 28px;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;"
        );

        Label tagline = new Label("Rent • Drive • Explore 🚗");
        tagline.setStyle(
                "-fx-font-size: 16px;" +
                "-fx-text-fill: #dcdcdc;"
        );

        Label info = new Label("Fast & Reliable Vehicle Booking System");
        info.setStyle("-fx-text-fill: #bbbbbb; -fx-font-size: 13px;");

        left.getChildren().addAll(appName, tagline, info);

        // ================= RIGHT SIDE (Login Form) =================
        VBox right = new VBox(15);
        right.setAlignment(Pos.CENTER);
        right.setPadding(new Insets(40));
        right.setPrefWidth(450);
        right.setStyle("-fx-background-color: #f8f9fa;");

        VBox card = new VBox(15);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));
        card.setMaxWidth(300);
        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 15, 0, 0, 5);"
        );

        Label loginTitle = new Label("Login");
        loginTitle.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        TextField username = new TextField();
        username.setPromptText("Username");
        styleInput(username);

        PasswordField password = new PasswordField();
        password.setPromptText("Password");
        styleInput(password);

        Label status = new Label();
        status.setTextFill(Color.RED);

        Button loginBtn = new Button("Login");
        loginBtn.setPrefHeight(40);
        loginBtn.setMaxWidth(Double.MAX_VALUE);
        loginBtn.setStyle(
                "-fx-background-color: #2c5364;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-background-radius: 8;"
        );

        // Hover effect
        loginBtn.setOnMouseEntered(e ->
                loginBtn.setStyle("-fx-background-color: #203a43; -fx-text-fill: white; -fx-background-radius: 8;")
        );
        loginBtn.setOnMouseExited(e ->
                loginBtn.setStyle("-fx-background-color: #2c5364; -fx-text-fill: white; -fx-background-radius: 8;")
        );

        // Login Logic (same as yours)
        loginBtn.setOnAction(e -> {
            String result = controller.login(username.getText(), password.getText());

            if (result.startsWith("SUCCESS")) {
                status.setText("Login successful");
                String role = result.split(":")[1];
                if (role.equals("admin")) {
                    AdminDashboardView.show(stage);
                } else {
                    CustomerDashboardView.show(stage);
                }
            } else {
                status.setText(result);
            }
        });

        card.getChildren().addAll(loginTitle, username, password, loginBtn, status);
        right.getChildren().add(card);

        // ================= ROOT =================
        HBox root = new HBox();
        root.getChildren().addAll(left, right);

        Scene scene = new Scene(root, 900, 600);
        stage.setScene(scene);
        stage.setTitle("Online Vehicle Rent");
        stage.show();
    }

    // ================= INPUT STYLE =================
    private static void styleInput(TextField field) {
        field.setPrefHeight(40);
        field.setMaxWidth(Double.MAX_VALUE);
        field.setStyle(
                "-fx-background-radius: 8;" +
                "-fx-border-radius: 8;" +
                "-fx-border-color: #ccc;" +
                "-fx-padding: 8;"
        );

        field.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                field.setStyle(
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-color: #2c5364;" +
                        "-fx-border-width: 2;" +
                        "-fx-padding: 8;"
                );
            } else {
                field.setStyle(
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-color: #ccc;" +
                        "-fx-padding: 8;"
                );
            }
        });
    }
}