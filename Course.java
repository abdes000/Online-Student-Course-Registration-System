
import java.util.ArrayList;

class Course {

    private String courseName;
    private int capacity;
    private ArrayList<Student> enrolledStudents;

    //Constructors
    public Course(String courseName, int capacity) {
        this.courseName = courseName;
        this.capacity = capacity;
        this.enrolledStudents = new ArrayList<>();
    }

    //Getters and Setters
    public boolean enrollStudent(Student student) {
        if (enrolledStudents.size() < capacity) {
            enrolledStudents.add(student);
            return true;
        }
        return false;
    }

    public int getEnrollmentCount() {
        return enrolledStudents.size();
    }

    public String getCourseName() {
        return courseName;
    }
}
