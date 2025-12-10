import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * StudentSystem class provides functionalities for students.
 * Students can self-register for courses in new trimesters.
 */

public class StudentSystem {

    public static void main(String[] args) {
        // Loading user, course, and course assignment databases
        Map<String, Function.CourseCredit> courseDatabase = Function.loadCourseData();
        Map<String, List<Function.CourseInfo>> studentDatabase = Function.loadStudentData();

        try (Scanner scanner = new Scanner(System.in)) {
            int choice;
            do {
                try{
                System.out.println("\n!!! Welcome Back Student !!!");
                System.out.println("1: Register Course");
                System.out.println("2: View Registered Course's");
                System.out.println("0: Exit");
                System.out.print("\nEnter your choice: ");
                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                    // Registering a course
                    System.out.print("\nEnter Your Trimester (1-3): ");
                    int trimesterOfCourse = scanner.nextInt();

                    System.out.print("Enter Course Code to Register: ");
                    String courseIdForRegister = scanner.next();

                    System.out.print("Enter Your Student ID: ");
                    String studentIdForRegister = scanner.next();

                    // Check if the student has already taken the maximum credits for the trimester
                    if (Function.checkCreditLimit(studentDatabase, courseDatabase, studentIdForRegister, trimesterOfCourse)) {
                        System.out.println("You have already taken the maximum credits for this trimester.");
                        break;
                    }

                    if (courseDatabase.containsKey(courseIdForRegister) && studentDatabase.containsKey(studentIdForRegister)) {
                        // Check if the course has prerequisites and if the student has taken them
                        if (Function.checkPrerequisites(courseIdForRegister, courseDatabase, studentDatabase, studentIdForRegister)) {
                            // Check if the student is already registered for the course
                            if (studentDatabase.containsKey(studentIdForRegister)) {
                                if (studentDatabase.get(studentIdForRegister).stream()
                                        .anyMatch(info -> info.getCourse().equalsIgnoreCase(courseIdForRegister))) {
                                    System.out.println("You are already registered for this course.");
                                } else {
                                    // Register the course
                                    List<Function.CourseInfo> studentCourses = studentDatabase.get(studentIdForRegister);
                                    int totalCredits = studentCourses.stream()
                                            .mapToInt(info -> courseDatabase.get(info.getCourse()).getCredit())
                                            .sum();

                                    // Check if registering the new course exceeds the credit requirement
                                    int creditRequired = courseDatabase.get(courseIdForRegister).getCreditRequired();
                                    if (totalCredits < creditRequired) {
                                        System.out.println("Registration failed! Haven't reached Credit Requirement for this course.");
                                    } else {
                                        studentCourses.add(new Function.CourseInfo(courseIdForRegister, trimesterOfCourse));
                                        System.out.println("Registration successful!");
                                        Function.saveStudentData(studentDatabase);
                                    }
                                }
                            } else {
                                // If no registrations yet, create a new list and add the registration
                                List<Function.CourseInfo> registrations = new ArrayList<>();
                                registrations.add(new Function.CourseInfo(courseIdForRegister, trimesterOfCourse));
                                studentDatabase.put(studentIdForRegister, registrations);
                                System.out.println("Registration successful!");
                                Function.saveStudentData(studentDatabase);
                            }
                        } else {
                            System.out.println("You haven't taken the prerequisites for this course.");
                        }
                    } else {
                        System.out.println("Course Code or Student ID does not exist!!");
                    }
                    break;


                    case 2:
                        // Viewing students assigned to a course
                        System.out.print("Enter Trimester (1-3): ");
                        int trimesterForReview = scanner.nextInt();

                        System.out.print("Enter Your Student ID: ");
                        String studentIdForReview = scanner.next();
                        Function.displayCourseData("database/student_data.txt", trimesterForReview, studentIdForReview);
                        break;

                    case 0:
                        System.out.println("\nExiting the program. Goodbye !!");
                        break;
                        
                    default:
                        System.out.println("\nInvalid choice. Please enter a valid option.");
                }

                } catch (java.util.InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a valid integer.");
                    scanner.nextLine(); // Consume the invalid input
                    choice = -1; // Set choice to an invalid value to avoid an infinite loop
                }
                
            } while (choice != 0);
        }
    }
}
