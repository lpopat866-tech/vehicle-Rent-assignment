package view;

import dao.VehicleDAO;
import javafx.collections.*;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import model.Vehicle;

public class VehicleView {

    public static VBox getView() {

        VehicleDAO dao = new VehicleDAO();

        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);

        VBox card = new VBox(10);
        card.getStyleClass().add("card");

        Label title = new Label("Vehicle Management");
        title.getStyleClass().add("title");

        TextField name = new TextField(); name.setPromptText("Vehicle Name");
        TextField model = new TextField(); model.setPromptText("Model");
        TextField brand = new TextField(); brand.setPromptText("Brand");
        TextField number = new TextField(); number.setPromptText("Vehicle Number");
        TextField color = new TextField(); color.setPromptText("Color");
        TextField type = new TextField(); type.setPromptText("Type");
        TextField fuel = new TextField(); fuel.setPromptText("Fuel Type");
        TextField capacity = new TextField(); capacity.setPromptText("Capacity");

        ComboBox<String> status = new ComboBox<>();
        status.getItems().addAll("available", "booked");
        status.setPromptText("Select Status");

        Label errorLabel = new Label();
        errorLabel.getStyleClass().add("error-label");

        Button add = new Button("Add Vehicle");
        add.getStyleClass().add("primary-btn");

        TableView<Vehicle> table = new TableView<>();

        table.getColumns().addAll(
                col("ID","id"),
                col("Name","vehicleName"),
                col("Model","model"),
                col("Brand","brand"),
                col("Number","vehicleNumber"),
                col("Color","color"),
                col("Type","type"),
                col("Fuel","fuelType"),
                col("Capacity","capacity"),
                col("Status","status")
        );

        ObservableList<Vehicle> data = FXCollections.observableArrayList(dao.getAllVehicles());
        table.setItems(data);

        add.setOnAction(e -> {

            errorLabel.setText(""); // clear old errors

            String vName = name.getText().trim();
            String vModel = model.getText().trim();
            String vBrand = brand.getText().trim();
            String vNumber = number.getText().trim();
            String vColor = color.getText().trim();
            String vType = type.getText().trim();
            String vFuel = fuel.getText().trim();
            String vCapacity = capacity.getText().trim();
            String vStatus = status.getValue();

            // Empty check
            if (vName.isEmpty() || vModel.isEmpty() || vBrand.isEmpty() ||
                vNumber.isEmpty() || vColor.isEmpty() || vType.isEmpty() ||
                vFuel.isEmpty() || vCapacity.isEmpty() || vStatus == null) {

                errorLabel.setText("All fields are required.");
                return;
            }

            // Letters only validation
            if (!vName.matches("[a-zA-Z ]+") ||
                !vBrand.matches("[a-zA-Z ]+") ||
                !vColor.matches("[a-zA-Z ]+") ||
                !vType.matches("[a-zA-Z ]+")) {

                errorLabel.setText("Name, Brand, Color, Type must contain only letters.");
                return;
            }

            // Vehicle number validation (basic)
            if (!vNumber.matches("[A-Za-z0-9-]+")) {
                errorLabel.setText("Invalid vehicle number format.");
                return;
            }

            // Capacity must be number
            if (!vCapacity.matches("\\d+")) {
                errorLabel.setText("Capacity must be a number.");
                return;
            }

            int cap = Integer.parseInt(vCapacity);

            try {
                Vehicle v = new Vehicle(
                        vName, vModel, vBrand,
                        vNumber, vColor, vType,
                        vFuel, cap, vStatus
                );

                dao.addVehicle(v);
                data.setAll(dao.getAllVehicles());

                // Clear fields after success
                name.clear();
                model.clear();
                brand.clear();
                number.clear();
                color.clear();
                type.clear();
                fuel.clear();
                capacity.clear();
                status.setValue(null);

            } catch (Exception ex) {
                ex.printStackTrace();
                errorLabel.setText("Error adding vehicle.");
            }
        });

        card.getChildren().addAll(
                title,
                name, model, brand, number, color, type, fuel, capacity, status,
                add,
                errorLabel,
                table
        );

        root.getChildren().add(card);

        return root;
    }

    private static TableColumn<Vehicle, ?> col(String title, String field){
        TableColumn<Vehicle, Object> col = new TableColumn<>(title);
        col.setCellValueFactory(new PropertyValueFactory<>(field));
        return col;
    }
}