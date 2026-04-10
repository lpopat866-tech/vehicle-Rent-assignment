package dao; //abstraction

import utils.DBConnection;
import view.BookingView.BookingRow;

import java.sql.*;
import java.util.*;

public class BookingDAO {

    // =========================
    // INSERT BOOKING
    // =========================
    public void addBooking(int vehicleId, int userId,
                           String bookingDate, String startDate, String endDate,
                           int totalDays, double ratePerDay, double totalAmount,
                           String contact) {

        String sql = "INSERT INTO bookings(vehicle_id, user_id, booking_date, start_date, end_date, total_days, rate_per_day, total_amount, contact, status) VALUES (?,?,?,?,?,?,?,?,?, 'active')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);
            ps.setInt(2, userId);
            ps.setString(3, bookingDate);
            ps.setString(4, startDate);
            ps.setString(5, endDate);
            ps.setInt(6, totalDays);
            ps.setDouble(7, ratePerDay);
            ps.setDouble(8, totalAmount);
            ps.setString(9, contact);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // GET BOOKINGS (JOIN)
    // =========================
    public List<BookingRow> getAllBookingsFull() {
        List<BookingRow> list = new ArrayList<>();

        String sql = "SELECT b.id, v.vehicle_name, u.username, " +
                     "b.start_date, b.end_date, b.total_days, " +
                     "b.rate_per_day, b.total_amount, b.contact, b.status " +
                     "FROM bookings b " +
                     "JOIN vehicles v ON b.vehicle_id = v.id " +
                     "JOIN users u ON b.user_id = u.id";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new BookingRow(
                        rs.getInt("id"),
                        rs.getString("vehicle_name"),
                        rs.getString("username"),
                        rs.getString("start_date"),
                        rs.getString("end_date"),
                        rs.getInt("total_days"),
                        rs.getDouble("rate_per_day"),
                        rs.getDouble("total_amount"),
                        rs.getString("contact"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public List<BookingRow> getBookingsByUser(int userId) {

        List<BookingRow> list = new ArrayList<>();

        String sql = "SELECT b.id, v.vehicle_name, u.username, " +
                     "b.start_date, b.end_date, b.total_days, " +
                     "b.rate_per_day, b.total_amount, b.contact, b.status " +
                     "FROM bookings b " +
                     "JOIN vehicles v ON b.vehicle_id = v.id " +
                     "JOIN users u ON b.user_id = u.id " +
                     "WHERE b.user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new BookingRow(
                        rs.getInt("id"),
                        rs.getString("vehicle_name"),
                        rs.getString("username"),
                        rs.getString("start_date"),
                        rs.getString("end_date"),
                        rs.getInt("total_days"),
                        rs.getDouble("rate_per_day"),
                        rs.getDouble("total_amount"),
                        rs.getString("contact"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // MARK AS RETURNED
    // =========================
    public void markAsReturned(int id) {
        String sql = "UPDATE bookings SET status = 'completed' WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}