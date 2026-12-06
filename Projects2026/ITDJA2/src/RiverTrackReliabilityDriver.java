public class RiverTrackReliabilityDriver {
    public static void main(String[] args) {
        RiverTrackContainerYard yard = new RiverTrackContainerYard();
        RiverTrackClientIndex directory = new RiverTrackClientIndex();

        //Attempt to register a container ID that already exists
        System.out.println("Checking unique insertion constraint");
        System.out.println(yard.registerContainer("RP-114982", "Bay 04, Row 02"));
        // Duplication attempt:
        System.out.println(yard.registerContainer("RP-114982", "Bay 09, Row 11"));
        System.out.println();

        //A lookup for a container ID that does not exist:
        System.out.println("Querying non-existent ID");
        System.out.println("Result: " + yard.getContainerPosition("RP-UNKNOWN999"));
        System.out.println();

        //A lookup performed on a completely empty client index configuration:
        System.out.println("Executing directory printing traversal on empty client index");
        directory.printAlphabeticalDirectory();
    }
}
