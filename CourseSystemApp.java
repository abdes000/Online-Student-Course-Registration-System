import java.util.Scanner;

public class CourseSystemApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OnlineCourseRegistrationSystem system = new OnlineCourseRegistrationSystem();
        while(true){
            System.out.println("--------------------------------------------------Course Registration App--------------------------------------------------");
            System.out.println("1. Register Student");
            System.out.println("2. Course Enrollment");
            System.out.println("3. Display Course Enrollment");
            System.out.println("4. Exit");
            System.out.print("Enter your choice(1-4): ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch(choice){
                case 1:
                    // 1. Register Student
                    System.out.println("--------------------------------------------------Student Registration--------------------------------------------------");
                    System.out.print("\tEnter Student ID: ");
                    String studentID = scanner.nextLine();
                    System.out.print("\tEnter Student Name: ");
                    String studentName = scanner.nextLine();
                    system.registerStudent(studentID, studentName);
                break;

                case 2:
                    // 2. Course Enrollment
                    System.out.println("--------------------------------------------------Course Enrollment--------------------------------------------------");
                    System.out.print("\tEnter Student ID: ");
                    String ID = scanner.nextLine();
                    system.displayAvailableCourses();
                    System.out.println("\tEnter Course Name: ");
                    String courseName = scanner.nextLine();
                    system.enrollCourse(ID, courseName);
                break;
                
                case 3:
                    // 3. Display Course Enrollment
                    System.out.println("--------------------------------------------------Display Course Enrollment--------------------------------------------------");
                    system.displayCourseEnrollment();
                break;

                case 4:
                    // 4. Exit
                    System.out.println("--------------------------------------------------Thank You--------------------------------------------------");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
