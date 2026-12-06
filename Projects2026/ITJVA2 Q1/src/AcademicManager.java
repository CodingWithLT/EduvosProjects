import java.util.HashMap;
import java.util.Set;
import java.util.Map;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Iterator;

//Queston 1.2
public class AcademicManager
{
    // Store all students for fast lookup by student ID using hashmap
    private Map<Integer, Student> studentMap = new HashMap<Integer, Student>();

    // Store course enrollments where each course contains multiple students using hashmap
    private Map<String, Set<Student>> courseEnrollments = new HashMap<String, Set<Student>>();
/*
Justify your choice of collection types:

HashMap<integer, Student> is used for student lookup because it maps a unique
key (the Integer ID) directly to a value object allowing for immediate retrieval.
Hashmap<String, set<Student>> matches courses to their respective classes.
The value uses a Hashset implementation because a set dynamically enforces uniqueness,
automatically preventing duplicate student assignments within the exact same course name.
Answer is in the Word document as well
 */

    public Student searchStudent(int studentID)
    {
        return studentMap.get(Integer.valueOf(studentID));
    }

    //Question 1.3
    //Add a student to the system while preventing duplicate entries
    public boolean addStudent(int studentID, String name)
    {
        boolean isAdded = false;
        Integer idKey = Integer.valueOf(studentID);

        if (studentMap.containsKey(idKey))
        {
            System.out.println("A student with ID " + studentID + " already exists.");
        }
        else
        {
            Student newStudent = new Student(studentID, name);
            studentMap.put(idKey, newStudent);
            System.out.println("Student " + name + " added to system.");
            isAdded = true;
        }
        return isAdded;
    }

    //Question 1.4
    //Enroll a student into a course while preventing duplicate enrollments
    public boolean enrollStudentInCourse(int studentID, String courseCode)
    {
        boolean isEnrolled = false;
        Student foundStudent = studentMap.get(Integer.valueOf(studentID));

        if (foundStudent == null)
        {
            System.out.println("Student ID " + studentID + " not found.");
        }
        else
        {
            // Used collection mapping for the course code
            Set<Student> classList = courseEnrollments.get(courseCode);
            if (classList == null)
            {
                classList = new HashSet<Student>();
                courseEnrollments.put(courseCode, classList);
            }

            // Prevent duplicate enrollments
            if (classList.contains(foundStudent))
            {
                System.out.println("Student is already registered in " + courseCode);
            }
            else
            {
                classList.add(foundStudent);
                System.out.println("Registered " + foundStudent.getName() + " into " + courseCode);
                isEnrolled = true;
            }
        }
        return isEnrolled;
    }


//Question 1.5

    //Nested explicit helper class to handle sorting configuration
    private class NameComparator implements Comparator<Student>
    {
        @Override
        public int compare(Student s1, Student s2)
        {
            return s1.getName().compareTo(s2.getName());
        }
    }

    public void displayStudentsSortedByName()
    {
        //Extract map values
        List<Student> studentsList = new ArrayList<Student>(studentMap.values());

        //Collection sort
        Collections.sort(studentsList, new NameComparator());

        System.out.println("\n- Students listed Alphabetically -");
        for (int i = 0; i < studentsList.size(); i++)
        {
            System.out.println(studentsList.get(i).toString());
        }
    }

//Question 1.6
//Display the number of students enrolled in each course

    public void displayEnrollmentCounts()
    {
        System.out.println("\n- Total Course Enrollments -");

        if (courseEnrollments.isEmpty())
        {
            System.out.println("No course enrollments exist.");
        }
        else
        {
            // Display the number of students enrolled in each course using a map entry and iterator
            Set<Map.Entry<String, Set<Student>>> courseEntries = courseEnrollments.entrySet();
            Iterator<Map.Entry<String, Set<Student>>> entryIterator = courseEntries.iterator();

            while (entryIterator.hasNext())
            {
                Map.Entry<String, Set<Student>> assignment = entryIterator.next();
                String code = assignment.getKey();
                int classTotal = assignment.getValue().size();

                System.out.println("Course ID: " + code + " Total students: " + classTotal);
            }
        }
    }

}

