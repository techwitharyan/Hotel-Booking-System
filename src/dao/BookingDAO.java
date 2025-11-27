package dao;

import model.Booking;
import java.sql.*;
import java.util.*;

public class BookingDAO {
    private final String URL = "jdbc:mysql://localhost:3306/hotel_booking?useSSL=false&serverTimezone=UTC";
    private final String USER = "root";
    private final String PASS = "Sitanshu@2006";

    // Utility method to get connection
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Add a new booking
    public boolean addBooking(Booking b) {
        String sql = "INSERT INTO bookings (name, room_type, check_in, check_out) VALUES (?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pst.setString(1, b.getName());
            pst.setString(2, b.getRoomType());
            pst.setDate(3, b.getCheckIn());
            pst.setDate(4, b.getCheckOut());
            
            int affectedRows = pst.executeUpdate();
            
            if (affectedRows == 0) {
                return false;
            }
            
            try (ResultSet generatedKeys = pst.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    b.setId(generatedKeys.getInt(1));
                }
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all bookings
    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings";
        
        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Booking b = new Booking();
                b.setId(rs.getInt("id"));
                b.setName(rs.getString("name"));
                b.setRoomType(rs.getString("room_type"));
                b.setCheckIn(rs.getDate("check_in"));
                b.setCheckOut(rs.getDate("check_out"));
                bookings.add(b);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }

    // Update booking
    public boolean updateBooking(Booking b) {
        String sql = "UPDATE bookings SET name=?, room_type=?, check_in=?, check_out=? WHERE id=?";
        
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, b.getName());
            pst.setString(2, b.getRoomType());
            pst.setDate(3, b.getCheckIn());
            pst.setDate(4, b.getCheckOut());
            pst.setInt(5, b.getId());
            
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete booking
    public boolean deleteBooking(int id) {
        String sql = "DELETE FROM bookings WHERE id=?";
        
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get single booking by ID
    public Booking getBookingById(int id) {
        String sql = "SELECT * FROM bookings WHERE id=?";
        
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    Booking b = new Booking();
                    b.setId(rs.getInt("id"));
                    b.setName(rs.getString("name"));
                    b.setRoomType(rs.getString("room_type"));
                    b.setCheckIn(rs.getDate("check_in"));
                    b.setCheckOut(rs.getDate("check_out"));
                    return b;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}