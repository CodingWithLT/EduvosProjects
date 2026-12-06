import java.util.Random;

//Question 2.1
public class Horse implements Runnable {
    private final String name;
    private int distanceCovered;
    private final int finishLine;
    private final RaceManager raceManager;
    private final Random random;

    //Constructor
    public Horse(String name, int finishLine, RaceManager raceManager) {
        this.name = name;
        this.distanceCovered = 0;
        this.finishLine = finishLine;
        this.raceManager = raceManager;
        this.random = new Random();
    }

    //Move forward method
    public void moveForward() {
        //Increment distance by a random value between 1 and 10
        int increment = random.nextInt(10) + 1;
        this.distanceCovered += increment;

        //Cap distance covered at the finish line
        if (this.distanceCovered > finishLine) {
            this.distanceCovered = finishLine;
        }
    }

    @Override
    public void run() {
        //Loop runs until the horse crosses the finish line
        while (this.distanceCovered < finishLine) {
            moveForward();
            try {
                //Random sleep intervals to simulate unpredictable racing pace
                Thread.sleep(random.nextInt(100) + 50);
            } catch (InterruptedException e) {
                System.out.println(name + " was interrupted.");
                Thread.currentThread().interrupt();
            }
        }
        //Record horse into finishing sequence upon completion
        raceManager.recordFinisher(this);
    }

    //Getters
    public String getName() {
        return name;
    }

    public int getDistanceCovered() {
        return distanceCovered;
    }
}
