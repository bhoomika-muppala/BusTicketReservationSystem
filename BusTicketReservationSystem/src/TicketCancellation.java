import java.sql.Connection;
import java.sql.PreparedStatement;

public class TicketCancellation {
    public void cancelTicket(int seatNumber) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "DELETE FROM passengers WHERE seat_number = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, seatNumber);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Ticket for seat " + seatNumber + " cancelled successfully.");
            } else {
                System.out.println("No booking found for seat " + seatNumber);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
