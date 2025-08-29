import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PassengerRecords {
    public void displayPassengers() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM passengers";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("----- Passenger List -----");
            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getInt("passenger_id") +
                    ", Name: " + rs.getString("name") +
                    ", Age: " + rs.getInt("age") +
                    ", Gender: " + rs.getString("gender") +
                    ", Seat: " + rs.getInt("seat_number")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
