import java.util.TreeMap;
import java.util.Map;

public class RiverTrackClientIndex {
    //Tree map
    private Map<String, String> clientDirectory;

    public RiverTrackClientIndex() {
        this.clientDirectory = new TreeMap<>();
    }

    public void addClient(String companyName, String clientCode) {
        clientDirectory.put(companyName, clientCode);
        System.out.println("Client Added: " + companyName);
    }

    public boolean checkClientExists(String companyName) {
        return clientDirectory.containsKey(companyName);
    }

    public void printAlphabeticalDirectory() {
        if (clientDirectory.isEmpty()) {
            System.out.println("Directory is empty.");
            return;
        }
        System.out.println("Directory alphabetically:");
        for (String client : clientDirectory.keySet()) {
            System.out.println(" - " + client);
        }
    }

    public static void main(String[] args) {
        RiverTrackClientIndex directory = new RiverTrackClientIndex();

        System.out.println("Demonstration:");
        directory.addClient("Mark Logistics", "CL-01");
        directory.addClient("Shipping Co", "CL-02");
        directory.addClient("Jimmy Containers", "CL-03");
        directory.addClient("Bobs Shipping", "CL-04");

        System.out.println("\nLookup Verification");
        String checkClient = "Mark Logistics";
        System.out.println("Does " + checkClient + " exist in billing profile? " + directory.checkClientExists(checkClient));
    }
}
