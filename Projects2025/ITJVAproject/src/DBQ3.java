import java.sql.*;

public class DBQ3 {

    public static void insertTicket(Question1 ticket) {

        try {

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/TrainDB",
                    "root",
                    "falsch"
            );

            String sql = "INSERT INTO tickets (name, destination, ticket_class, price) VALUES (?, ?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, ticket.getPassengerName());
            stmt.setString(2, ticket.getDestination());
            stmt.setString(3, ticket.getTicketClass());
            stmt.setDouble(4, ticket.getBasePrice());

            stmt.executeUpdate();

            conn.close();

            System.out.println("Saved");

        } catch (Exception e) {
            System.out.println("Error " + e.getMessage());
        }


    }

}