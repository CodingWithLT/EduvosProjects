import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String name, destination, ticketClass;

        double basePrice = 0;

        System.out.print("Enter passengers name: ");
        name = input.nextLine();

        System.out.print("Enter the destination: ");
        destination = input.nextLine();

        while (true) {
            System.out.print("Enter class (Economy/Business): ");
            ticketClass = input.nextLine();

            if (ticketClass.equalsIgnoreCase("Economy") ||
                    ticketClass.equalsIgnoreCase("Business")) {
                break;
            } else {
                System.out.println("Invalid class");
            }
        }

        while (true) {
            try {
                System.out.print("Enter base price: ");
                basePrice = input.nextDouble();
                break;
            } catch (Exception e) {
                System.out.println("Enter a number.");
                input.next();
            }
        }
        Question1 ticket = new Question1(name, destination, ticketClass, basePrice);
        ticket.printTicket();
        input.close();


    }

}
