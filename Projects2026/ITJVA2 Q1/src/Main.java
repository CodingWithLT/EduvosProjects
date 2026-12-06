import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame implements ActionListener {

    private AcademicManager manager = new AcademicManager();

    private JLabel lblID = new JLabel("ID:               ");
    private JLabel lblName = new JLabel("Name:        ");
    private JLabel lblCourse = new JLabel("Course:     ");


    private JTextField txtID = new JTextField(25);
    private JTextField txtName = new JTextField(25);
    private JTextField txtCourse = new JTextField(25);

    private JButton btnSearch = new JButton("Search");
    private JButton btnAdd = new JButton("Add");
    private JButton btnEnroll = new JButton("Enroll");
    private JButton btnViewStud = new JButton("View Students");
    private JButton btnViewCourse = new JButton("View Courses Enrolled");

    public Main()
    {
        //UI
        super("Student Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 250);
        setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));


        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row1.add(lblID);
        row1.add(txtID);

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row2.add(lblName);
        row2.add(txtName);

        JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row3.add(lblCourse);
        row3.add(txtCourse);


        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        buttonRow.add(btnSearch);
        buttonRow.add(btnAdd);
        buttonRow.add(btnEnroll);


        JPanel buttonRow2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        buttonRow2.add(btnViewStud);
        buttonRow2.add(btnViewCourse);

        add(row1);
        add(row2);
        add(row3);
        add(buttonRow);
        add(buttonRow2);

        //Link buttons
        btnSearch.addActionListener(this);
        btnAdd.addActionListener(this);
        btnEnroll.addActionListener(this);
        btnViewStud.addActionListener(this);
        btnViewCourse.addActionListener(this);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == btnSearch) {

            int id = Integer.parseInt(txtID.getText().trim());
            Student match = manager.searchStudent(id);
            if (match != null) {
                txtName.setText(match.getName());JOptionPane.showMessageDialog(this, "Search result: \n" + match.toString());
            } else {
                JOptionPane.showMessageDialog(this, "Error: Student ID record does not exist.");
            }


        }else if (source == btnAdd) {
            try {
                int id = Integer.parseInt(txtID.getText().trim());
                String name = txtName.getText().trim();
                // Call method addStudent from Academicmanager
                manager.addStudent(id, name);
                JOptionPane.showMessageDialog(this, "Student added.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid ID.");
            }



        } else if (source == btnEnroll) {
            try {
                int id = Integer.parseInt(txtID.getText().trim());
                String courseCode = txtCourse.getText().trim().toUpperCase();

                if (courseCode.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Course input cannot be empty.");
                } else {
                    //Call method enrollStudentInCourse from academicManager and input value if true
                    boolean success = manager.enrollStudentInCourse(id, courseCode);
                    if (success)
                    {
                        JOptionPane.showMessageDialog(this, "Student enrolled in " + courseCode);
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(this, "Error:\n Ensure Student ID is valid.\n Student cannot be enrolled twice.");
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: Ensure ID field is filled.");
            }

        } else if (source == btnViewStud) {
            manager.displayStudentsSortedByName();
            JOptionPane.showMessageDialog(this, "Output in console.");

        } else if (source == btnViewCourse) {
            manager.displayEnrollmentCounts();
            JOptionPane.showMessageDialog(this, "Output in console.");
        }

    }

    public static void main(String[] args)
    {
        Main frame = new Main();
        frame.setVisible(true);
    }
}

