import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TicketBooking {
    public void bookTicket(Passenger passenger) {
        try (Connection conn = DBConnection.getConnection()) {
            // Check if seat is available
            String checkSeat = "SELECT * FROM passengers WHERE seat_number = ?";
            PreparedStatement psCheck = conn.prepareStatement(checkSeat);
            psCheck.setInt(1, passenger.getSeatNumber());
            ResultSet rs = psCheck.executeQuery();
            if (rs.next()) {
                System.out.println("Seat already booked! Please choose another seat.");
                return;
            }

            // Book the seat
            String sql = "INSERT INTO passengers (name, age, gender, seat_number) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, passenger.getName());
            ps.setInt(2, passenger.getAge());
            ps.setString(3, passenger.getGender());
            ps.setInt(4, passenger.getSeatNumber());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Ticket booked successfully for " + passenger.getName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
