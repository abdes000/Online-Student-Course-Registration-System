
import java.util.HashMap;

class OnlineCourseRegistrationSystem {

    private HashMap<String, Student> students;
    private HashMap<String, Course> courses;

    //Constructor
    public OnlineCourseRegistrationSystem() {
        students = new HashMap<>();
        courses = new HashMap<>();
        initializeCourses();
    }

    //Initialize Courses
    private void initializeCourses() {
        courses.put("Java", new Course("Java", 2));
        courses.put("Data Structures", new Course("Data Structures", 2));
        courses.put("DBMS", new Course("DBMS", 2));
    }

    //Display the available courses
    public void displayAvailableCourses() {
        System.out.println("Available Courses: \n\t" + courses.keySet());
    }

    //Register Student
    public void registerStudent(String studentID, String studentName) {
        if (students.containsKey(studentID)) {
            System.out.println("Student already exists.");
            return;
        }
        Student student = new Student(studentID, studentName);
        students.put(studentID, student);
        System.out.println("Student Registered Successfully!");
    }

    //Enroll Course
    public void enrollCourse(String studentID, String courseName) {
        if (!students.containsKey(studentID)) {
            System.out.println("Student not found!");
            return;
        }
        if (!courses.containsKey(courseName)) {
            System.out.println("Course not found!");
            return;
        }
        Student student = students.get(studentID);
        Course course = courses.get(courseName);
        if (course.enrollStudent(student)) {
            System.out.println("Enrollment Successful!");
        } else {
            System.out.println("Course is full!");
        }
    }

    //Display Enrollment
    public void displayCourseEnrollment() {
        System.out.println("\nCourse Enrollment Details: ");
        for (Course course : courses.values()) {
            System.out.println(
                    course.getCourseName()
                    + " -> " + course.getEnrollmentCount()
                    + " students "
            );
        }
    }
}
