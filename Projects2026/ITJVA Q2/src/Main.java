import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("Connected\n");

        final int FinishLine = 100;
        RaceManager manager = new RaceManager();

        // Call the simulation method
        runSimulation(manager, FinishLine);
    }

    //Question 2.3 and 2.4 Race Simulation method
    public static void runSimulation(RaceManager manager, int finishLine) {
        //Create the horse instances
        Horse h1 = new Horse("Thunder", finishLine, manager);
        Horse h2 = new Horse("Blaze", finishLine, manager);
        Horse h3 = new Horse("Storm", finishLine, manager);
        Horse h4 = new Horse("Lightning", finishLine, manager);

    //Question 2.2 Register horses to Racemanager
        manager.addHorse(h1);
        manager.addHorse(h2);
        manager.addHorse(h3);
        manager.addHorse(h4);

        //Call display participants
        displayParticipants(manager);

    //Question 2.3 Wrap the Runnable horses inside Thread objects
        List<Thread> raceThreads = new ArrayList<>();
        raceThreads.add(new Thread(h1));
        raceThreads.add(new Thread(h2));
        raceThreads.add(new Thread(h3));
        raceThreads.add(new Thread(h4));

    //Question 2.3 Simultaneously start all concurrent horse threads
        for (Thread thread : raceThreads) {
            thread.start();
        }

    //Question 2.4 Ensure the system waits until all threads finish running
        for (Thread thread : raceThreads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println("Race execution thread was interrupted.");
                Thread.currentThread().interrupt();
            }
        }

    //Question 2.5 Display results
        displayResults(manager);
    }

    //Added display participants since it was not being used
    public static void displayParticipants(RaceManager manager) {
        System.out.println("Registered Participants: ");
        List<Horse> participantsList = manager.getParticipants();
        for (Horse h : participantsList) {
            System.out.println(h.getName() + ": Ready at Starting gate");
        }
        System.out.println("\n");
    }

// 2.5 Results method
    public static void displayResults(RaceManager manager) {
        System.out.println("\nFinal Results:");
        List<Horse> results = manager.getFinishingOrder();

        for (int i = 0; i < results.size(); i++) {
            Horse h = results.get(i);
            System.out.println((i + 1) + ". " + h.getName() + " (Distance: " + h.getDistanceCovered() + ")");
        }
    }
}
