package view;

import dao.*;
import javafx.collections.*;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import model.*;

import java.time.temporal.ChronoUnit;

public class BookingView {

    public static VBox getView() {

        BookingDAO dao = new BookingDAO();
        VehicleDAO vdao = new VehicleDAO();
        UserDAO udao = new UserDAO();

        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);

        VBox card = new VBox(15);
        card.getStyleClass().add("card");

        Label title = new Label("Booking Management");

        // ======================
        // FORM
        // ======================

        ComboBox<Vehicle> vehicle = new ComboBox<>();
        vehicle.getItems().addAll(vdao.getAllVehicles());
        vehicle.setPromptText("Select Vehicle");

        ComboBox<User> user = new ComboBox<>();
        user.getItems().addAll(udao.getAllUsers());
        user.setPromptText("Select User");

        DatePicker bookingDate = new DatePicker();
        bookingDate.setPromptText("Booking Date");

        DatePicker start = new DatePicker();
        start.setPromptText("Start Date");

        DatePicker end = new DatePicker();
        end.setPromptText("End Date");

        TextField days = new TextField();
        days.setPromptText("Total Days (auto)");
        days.setEditable(false);

        TextField rate = new TextField();
        rate.setPromptText("Rate Per Day");

        TextField total = new TextField();
        total.setPromptText("Total Amount (auto)");
        total.setEditable(false);

        TextField contact = new TextField();
        contact.setPromptText("Contact Number");

        Button add = new Button("Create Booking");
        Button returnBtn = new Button("Mark as Returned");

        Label msg = new Label();

        // ======================
        // AUTO DAYS CALCULATION
        // ======================

        start.valueProperty().addListener((obs, o, n) -> calculateDays(start, end, days));
        end.valueProperty().addListener((obs, o, n) -> calculateDays(start, end, days));

        // ======================
        // AUTO TOTAL CALCULATION
        // ======================

        rate.textProperty().addListener((obs, o, n) -> {
            try {
                int d = Integer.parseInt(days.getText());
                double r = Double.parseDouble(n);
                total.setText(String.valueOf(d * r));
            } catch (Exception ignored) {}
        });

        // ======================
        // TABLE
        // ======================

        TableView<BookingRow> table = new TableView<>();

        table.getColumns().addAll(
                col("ID", "id"),
                col("Vehicle", "vehicle"),
                col("User", "user"),
                col("Start", "startDate"),
                col("End", "endDate"),
                col("Days", "days"),
                col("Rate", "rate"),
                col("Total", "total"),
                col("Contact", "contact"),
                col("Status", "status")
        );

        ObservableList<BookingRow> data =
                FXCollections.observableArrayList(dao.getAllBookingsFull());

        table.setItems(data);

        // ======================
        // ADD BOOKING
        // ======================

        add.setOnAction(e -> {
            try {
                dao.addBooking(
                        vehicle.getValue().getId(),
                        user.getValue().getId(),
                        bookingDate.getValue().toString(),
                        start.getValue().toString(),
                        end.getValue().toString(),
                        Integer.parseInt(days.getText()),
                        Double.parseDouble(rate.getText()),
                        Double.parseDouble(total.getText()),
                        contact.getText()
                );

                data.setAll(dao.getAllBookingsFull());
                msg.setText("Booking created");

            } catch (Exception ex) {
                msg.setText("Error: fill all fields");
                ex.printStackTrace();
            }
        });

        // ======================
        // MARK AS RETURNED
        // ======================

        returnBtn.setOnAction(e -> {
            BookingRow selected = table.getSelectionModel().getSelectedItem();

            if (selected != null) {
                dao.markAsReturned(selected.getId());
                data.setAll(dao.getAllBookingsFull());
            }
        });

        // ======================
        // LAYOUT
        // ======================

        card.getChildren().addAll(
                title,
                vehicle, user,
                bookingDate, start, end,
                days, rate, total,
                contact,
                add, returnBtn,
                msg,
                table
        );

        root.getChildren().add(card);

        return root;
    }

    // ======================
    // HELPER METHODS
    // ======================

    private static void calculateDays(DatePicker start, DatePicker end, TextField days) {
        try {
            if (start.getValue() != null && end.getValue() != null) {
                long d = ChronoUnit.DAYS.between(start.getValue(), end.getValue());
                days.setText(String.valueOf(d));
            }
        } catch (Exception ignored) {}
    }

    private static TableColumn<BookingRow, ?> col(String title, String field) {
        TableColumn<BookingRow, Object> col = new TableColumn<>(title);
        col.setCellValueFactory(new PropertyValueFactory<>(field));
        return col;
    }

    // ======================
    // TABLE MODEL
    // ======================

    public static class BookingRow {
        int id;
        String vehicle, user, startDate, endDate;
        int days;
        double rate, total;
        String contact, status;

        public BookingRow(int id, String vehicle, String user,
                          String startDate, String endDate,
                          int days, double rate, double total,
                          String contact, String status) {
            this.id = id;
            this.vehicle = vehicle;
            this.user = user;
            this.startDate = startDate;
            this.endDate = endDate;
            this.days = days;
            this.rate = rate;
            this.total = total;
            this.contact = contact;
            this.status = status;
        }

        public int getId() { return id; }
        public String getVehicle() { return vehicle; }
        public String getUser() { return user; }
        public String getStartDate() { return startDate; }
        public String getEndDate() { return endDate; }
        public int getDays() { return days; }
        public double getRate() { return rate; }
        public double getTotal() { return total; }
        public String getContact() { return contact; }
        public String getStatus() { return status; }
    }
}