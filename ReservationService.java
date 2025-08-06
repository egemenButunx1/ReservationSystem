package com.example;



import java.sql.*;


public class ReservationService {
    public void addReservation(Reservation reservation) {
        String sql = "INSERT INTO reservations (customer_id, check_in, check_out, room_number) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, reservation.getCustomerId());
            pstmt.setDate(2, Date.valueOf(reservation.getCheckIn()));
            pstmt.setDate(3, Date.valueOf(reservation.getCheckOut()));
            pstmt.setInt(4, reservation.getRoomNumber());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
