import java.util.ArrayList;

public class Question2 {

    private ArrayList<Question1> tickets = new ArrayList<>();


    public void addTicket(Question1 ticket) {
        tickets.add(ticket);
    }


    public String getAllTickets() {
        StringBuilder sb = new StringBuilder();

        for (Question1 t : tickets) {
            sb.append(t.getTicketDetails());
        }

        return sb.toString();
    }

    public String searchByDestination(String dest) {

        String result = "";

        for (Question1 t : tickets) {

            if (t.getDestination().equalsIgnoreCase(dest)) {

                result += t.getTicketDetails();
            }
        }

        if (result.equals("")) {
            return "No tickets found";
        }

        return result;
    }
}
