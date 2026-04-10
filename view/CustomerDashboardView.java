package view;

import controller.CustomerController;
import dao.BookingDAO;
import javafx.collections.*;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.User;
import utils.Session;

public class CustomerDashboardView {

    public static void show(Stage stage) {

        CustomerController controller = new CustomerController();
        BookingDAO bookingDAO = new BookingDAO();
        User currentUser = Session.getUser();

        BorderPane root = new BorderPane();

        // ======================
        // SIDEBAR
        // ======================

        VBox sidebar = new VBox(10);
        sidebar.setStyle(Styles.SIDEBAR);

        Label title = new Label("Customer");
        title.setStyle(Styles.SIDEBAR_TITLE);

        Button bookingsBtn = new Button("My Bookings");
        Button logout = new Button("Logout");

        bookingsBtn.setStyle(Styles.SIDEBAR_BTN);
        logout.setStyle(Styles.SIDEBAR_BTN);

        sidebar.getChildren().addAll(title, bookingsBtn, logout);

        // ======================
        // CENTER AREA (DYNAMIC)
        // ======================

        StackPane center = new StackPane();

        // ======================
        // DEFAULT HOME VIEW
        // ======================

        VBox home = new VBox(20);
        home.setAlignment(Pos.CENTER);

        Label welcome = new Label(controller.getWelcome());
        welcome.setStyle(Styles.TITLE);

        home.getChildren().add(welcome);

        center.getChildren().add(home);

        // ======================
        // BOOKINGS VIEW
        // ======================

        VBox bookingView = new VBox(20);
        bookingView.setAlignment(Pos.CENTER);

        Label bookingTitle = new Label("My Bookings");
        bookingTitle.setStyle(Styles.TITLE);

        TableView<BookingView.BookingRow> table = new TableView<>();

        table.getColumns().addAll(
                col("Vehicle", "vehicle"),
                col("Start", "startDate"),
                col("End", "endDate"),
                col("Days", "days"),
                col("Total", "total"),
                col("Status", "status")
        );

        ObservableList<BookingView.BookingRow> data =
                FXCollections.observableArrayList(
                        bookingDAO.getBookingsByUser(currentUser.getId())
                );

        table.setItems(data);

        bookingView.getChildren().addAll(bookingTitle, table);

        // ======================
        // BUTTON ACTIONS
        // ======================

        bookingsBtn.setOnAction(e -> {
            data.setAll(bookingDAO.getBookingsByUser(currentUser.getId()));
            center.getChildren().setAll(bookingView);
        });

        logout.setOnAction(e -> {
            controller.logout();
            LoginView.show(stage);
        });

        // ======================
        // FINAL LAYOUT
        // ======================

        root.setLeft(sidebar);
        root.setCenter(center);

        stage.setScene(new Scene(root, 1000, 600));
    }

    // ======================
    // TABLE COLUMN HELPER
    // ======================

    private static TableColumn<BookingView.BookingRow, ?> col(String title, String field) {
        TableColumn<BookingView.BookingRow, Object> col = new TableColumn<>(title);
        col.setCellValueFactory(new PropertyValueFactory<>(field));
        return col;
    }
}