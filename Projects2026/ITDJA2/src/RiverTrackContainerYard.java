import java.util.HashMap;
import java.util.Map;

public class RiverTrackContainerYard {
    private Map<String, String> containerYard;

    public RiverTrackContainerYard() {
        this.containerYard = new HashMap<>();
    }

    // Registers a new container position (R1 / R2)
    public String registerContainer(String containerId, String position) {
        if (containerYard.containsKey(containerId)) {
            return "Error: Duplicate " + containerId + " registered at " + containerYard.get(containerId);
        }
        containerYard.put(containerId, position);
        return "Registered Container " + containerId + " at position " + position;
    }

    //Instantly looks up a container position (R1)
    public String getContainerPosition(String containerId) {
        if (!containerYard.containsKey(containerId)) {
            return "Error Container ID: " + containerId + " not found.";
        }
        return containerYard.get(containerId);
    }

    public static void main(String[] args) {
        RiverTrackContainerYard yard = new RiverTrackContainerYard();

        System.out.println("Demonstration:");
        System.out.println(yard.registerContainer("RP-114982", "Bay 04, Row 02, Tier 1"));
        System.out.println(yard.registerContainer("RP-228491", "Bay 01, Row 05, Tier 3"));
        System.out.println(yard.registerContainer("RP-774829", "Bay 12, Row 01, Tier 2"));
        System.out.println(yard.registerContainer("RP-993811", "Bay 08, Row 03, Tier 4"));

        System.out.println("\nRetrieval Test");
        String target = "RP-114982";
        System.out.println("Location for " + target + " is in " + yard.getContainerPosition(target));
    }
}
