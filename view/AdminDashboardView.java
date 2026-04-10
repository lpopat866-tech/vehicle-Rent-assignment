package view;

import controller.AdminController;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AdminDashboardView {

    public static void show(Stage stage) {

        AdminController controller = new AdminController();

        BorderPane root = new BorderPane();

        VBox sidebar = new VBox();
        sidebar.getStyleClass().add("sidebar");

        Label title = new Label("Admin Panel");
        title.getStyleClass().add("sidebar-title");

        Button users = new Button("Users");
        Button vehicles = new Button("Vehicles");
        Button bookings = new Button("Bookings");
        Button logout = new Button("Logout");

        users.getStyleClass().add("sidebar-btn");
        vehicles.getStyleClass().add("sidebar-btn");
        bookings.getStyleClass().add("sidebar-btn");
        logout.getStyleClass().add("sidebar-btn");

        sidebar.getChildren().addAll(title, users, vehicles, bookings, logout);

        // Dynamic content
        StackPane content = new StackPane();

        Label welcome = new Label(controller.getWelcome());
        welcome.getStyleClass().add("title");
        content.getChildren().add(welcome);

        // Navigation
        users.setOnAction(e -> content.getChildren().setAll(UsersView.getView()));
        vehicles.setOnAction(e -> content.getChildren().setAll(VehicleView.getView()));
        bookings.setOnAction(e -> content.getChildren().setAll(BookingView.getView()));

        logout.setOnAction(e -> {
            controller.logout();
            LoginView.show(stage);
        });

        root.setLeft(sidebar);
        root.setCenter(content);

        Scene scene = new Scene(root, 1000, 600);
        scene.getStylesheets().add(
                AdminDashboardView.class.getResource("styles.css").toExternalForm()
        );

        stage.setScene(scene);
    }
}