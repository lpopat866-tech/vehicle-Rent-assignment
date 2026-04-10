package dao;

import model.Vehicle;
import utils.DBConnection;

import java.sql.*;
import java.util.*;

public class VehicleDAO {

    public void addVehicle(Vehicle v) {
        String sql = "INSERT INTO vehicles(vehicle_name, model, brand, vehicle_number, color, type, fuel_type, capacity, status) VALUES (?,?,?,?,?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, v.getVehicleName());
            ps.setString(2, v.getModel());
            ps.setString(3, v.getBrand());
            ps.setString(4, v.getVehicleNumber());
            ps.setString(5, v.getColor());
            ps.setString(6, v.getType());
            ps.setString(7, v.getFuelType());
            ps.setInt(8, v.getCapacity());
            ps.setString(9, v.getStatus());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Vehicle> getAllVehicles() {
        List<Vehicle> list = new ArrayList<>();
        String sql = "SELECT * FROM vehicles";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Vehicle(
                        rs.getInt("id"),
                        rs.getString("vehicle_name"),
                        rs.getString("model"),
                        rs.getString("brand"),
                        rs.getString("vehicle_number"),
                        rs.getString("color"),
                        rs.getString("type"),
                        rs.getString("fuel_type"),
                        rs.getInt("capacity"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}