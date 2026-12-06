public class Question1 {

   private String passengerName;
   private String destination;
   private String ticketClass;
   private double basePrice;

   public Question1(String passengerName, String destination, String ticketClass, double basePrice){
       this.passengerName = passengerName;
       this.destination = destination;
       this.ticketClass = ticketClass;
       this.basePrice = basePrice;

   }

    public String getPassengerName() {
        return passengerName;
    }

    public String getDestination() {
        return destination;
    }

    public String getTicketClass() {
        return ticketClass;
    }

    public double getBasePrice() {
        return basePrice;
    }

    //Question 1.4

    public double calcPrice() {
        if (ticketClass.equalsIgnoreCase("Business")) {
            return basePrice * 1.5;
        } else {
            return basePrice;
        }
    }

    public void printTicket() {
        System.out.println("\n====Train Ticket Details:====");
        System.out.println("Passenger Name: " + passengerName);
        System.out.println("Destination: " + destination);
        System.out.println("Class: " + ticketClass);
        System.out.printf("Total Price: R%.2f\n", calcPrice());
    }

    public String getTicketDetails() {
        return "Passenger: " + passengerName +
                "\nDestination: " + destination +
                "\nClass: " + ticketClass +
                "\nPrice: R" + String.format("%.2f", calcPrice()) +
                "\n-------------------------\n";
    }
}

