import java.util.Scanner;

/**
 * LecturerSystem class provides functionalities for lecturers.
 * Lecturers can view the list of students registered for a specific course.
 */

public class LecturerSystem {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int choice;
            do {
                try{
                System.out.println("\n!!! Welcome Back Lecturer !!!");
                System.out.println("1: View Course's Student");
                System.out.println("0: Exit");
                System.out.print("\nEnter your choice: ");
                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        // Viewing students assigned to a course
                        System.out.print("Enter Trimester (1-3): ");
                        int trimesterForReview = scanner.nextInt();

                        System.out.print("Enter Course Code to view: ");
                        String courseIdForReview = scanner.next();
                        Function.displayStudentData("database/student_data.txt", trimesterForReview, courseIdForReview);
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
