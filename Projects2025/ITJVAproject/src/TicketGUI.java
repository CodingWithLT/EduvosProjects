import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class TicketGUI extends JFrame {

    JTextField nameField = new JTextField();
    JTextField destinationField = new JTextField();
    JTextField classField = new JTextField();

    Question2 manager = new Question2();

    JTextArea displayArea = new JTextArea();


    public TicketGUI() {

        setTitle("Train Ticket system");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2));

        panel.add(new JLabel("Passenger name:"));
        panel.add(nameField);

        panel.add(new JLabel("Destination:"));
        panel.add(destinationField);

        panel.add(new JLabel("Clas:"));
        panel.add(classField);

        JButton button = new JButton("Add ticket");
        panel.add(button);

        add(panel, BorderLayout.NORTH);

        add(new JScrollPane(displayArea), BorderLayout.CENTER);


        button.addActionListener(e -> {

            String name = nameField.getText();
            String dest = destinationField.getText();
            String cls = classField.getText();


            if (name.isEmpty() || dest.isEmpty() || cls.isEmpty()) {
                displayArea.setText("Please fill all fields");
                return;
            }


            Question1 ticket = new Question1(name, dest, cls, 1000);

            manager.addTicket(ticket);

            DBQ3.insertTicket(ticket);

            displayArea.setText(manager.getAllTickets());

            nameField.setText("");
            destinationField.setText("");
            classField.setText("");
        });
    }

    public static void main(String[] args) {
        new TicketGUI().setVisible(true);
    }
}