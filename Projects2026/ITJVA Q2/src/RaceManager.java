import java.util.List;
import java.util.ArrayList;

//Question 2.2
public class RaceManager {
//Storing horse participants and positions
    private final List<Horse> participants;
    private final List<Horse> finishingOrder;

    public RaceManager() {
        this.participants = new ArrayList<>();
        this.finishingOrder = new ArrayList<>();
    }
/*
Question 2.2 Justification

ArrayLists have dynamic resizing meaning it grows dynamically as items are added
,making it suitable for the race entries. An arraylist also holds the order in which
an item was added in meaning for the finishingOrder and arraylist is perfect.
The method recordFinisher uses "synchronized" to ensure unsynchronized writes do not corrupt
Answer is in the Word document as well
 */

    //Add horse method
    public void addHorse(Horse horse) {
        participants.add(horse);
    }

    //Completing horse threads
    public synchronized void recordFinisher(Horse horse) {
        finishingOrder.add(horse);
        System.out.println(horse.getName() + " has finished!");
    }

    //Get Final results
    public List<Horse> getFinishingOrder() {
        return finishingOrder;
    }

    //Get participants
    public List<Horse> getParticipants() {
        return participants;
    }

}
