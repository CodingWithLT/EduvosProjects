import java.util.Objects;

public class Student {
    // Attributes
    private int studentId;
    private String name;

    // Constructor
    public Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    // Get and set Student id and name
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Override equals()
    @Override
    public boolean equals(Object obj) {
        // Check if the object is compared with itself
        if (this == obj) {
            return true;
        }
        // Check if the other object is empty
        if (obj == null){
            return false;
        }

        //Check for types of objects
        if (this.getClass() != obj.getClass()) {
            return false;
        }

        Student otherStudent = (Student) obj;
        return this.studentId == otherStudent.studentId;
    }

    // Override hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

}