import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/** The AdminSystem class provides functionalities for an admin user.
    Admins can create new students, lecturers, and courses, assign courses to lecturers, 
    and view the list of students or lecturers registered or assigned to a specific course. **/

class User {
    private String id;
    private String password;

    /** Constructor for the User class.
        @param id The ID of the user.
        @param password The password of the user. **/

    public User(String id, String password) {
        this.id = id;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Password: " + password;
    }
}

// The Student class represents a student user.

class Student extends User {
    /** Constructor for the Student class.
        @param id The ID of the student.
        @param password The password of the student. **/

    public Student(String id, String password) {
        super(id, password);
    }

    @Override
    public String toString() {
        return "Student [" + super.toString() + "]";
    }
}

// The Lecturer class represents a lecturer user.
 
class Lecturer extends User {

    /** Constructor for the Lecturer class.
        @param id The ID of the lecturer.
        @param password The password of the lecturer. **/

    public Lecturer(String id, String password) {
        super(id, password);
    }

    @Override
    public String toString() {
        return "Lecturer [" + super.toString() + "]";
    }
}


// The Course class represents a course.

class Course {
    private String id;
    private List<String> preRequisite;
    private int credit;
    private int creditRequired;

    /** Constructor for the Course class.
        @param id The ID of the course.
        @param preRequisite The prerequisites for the course.
        @param credit The credit hours of the course.
        @param creditRequired The required credit hours for the course. **/

    public Course(String id, List<String> preRequisite, int credit, int creditRequired) {
        this.id = id;
        this.preRequisite = preRequisite;
        this.credit = credit;
        this.creditRequired = creditRequired;
    }

    public String getId() {
        return id;
    }

    public List<String> getPreRequisite() {
        return preRequisite;
    }

    public int getCredit() {
        return credit;
    }

    public int getCreditRequired() {
        return creditRequired;
    }
    
    @Override
    public String toString() {
        return "Course [ID: " + id + ", Pre-requisite: " + preRequisite + ", Course Credit: " + credit + ", Credit Required: " + creditRequired + "]";
    }
}


/** The Admin class provides functionalities for an admin user.
    Admins can create new students, lecturers, and courses. **/

class Admin {

// Constructor for the Admin class.

    public Admin() {

    }

    /** Creates a new student with the specified ID and password.
        @param id The ID of the student.
        @param password The password of the student. **/

    public void createStudent(String id, String password) {
        System.out.println("Student created: " + new Student(id, password));
    }

    /** Creates a new lecturer with the specified ID and password.
        @param id The ID of the lecturer.
        @param password The password of the lecturer. **/

    public void createLecturer(String id, String password) {
        System.out.println("Lecturer created: " + new Lecturer(id, password));
    }

    /** Creates a new course with the specified ID, prerequisites, credit hours, and required credit hours.
        @param id The ID of the course.
        @param preRequisite The prerequisites for the course.
        @param credit The credit hours of the course.
        @param creditRequired The required credit hours for the course. **/

    public void createCourse(String id, List<String> preRequisite, int credit, int creditRequired) {
        System.out.println("Course created: " + new Course(id, preRequisite, credit, creditRequired));
    }
}

// The AdminSystem class provides functionalities for an admin user.

public class AdminSystem {
    public static void main(String[] args) {
        Admin admin = new Admin();
        Map<String, Function.UserInfo> userDatabase = Function.loadUserData();
        Map<String, Function.CourseCredit> courseDatabase = Function.loadCourseData();
        Map<String, List<Function.CourseInfo>> lecturerDatabase = Function.loadLecturerData();

        System.out.println("\n!!! Welcome Back Admin !!!");

        try (Scanner scanner = new Scanner(System.in)) {
            int choice;
            do {
                try {
                System.out.println("\n1: Create Student");
                System.out.println("2: Create Lecturer");
                System.out.println("3: Create Course");
                System.out.println("4: Assign Course to Lecturer");
                System.out.println("5: View Course's Student");
                System.out.println("6: View Course's Lecturer");
                System.out.println("0: Exit");
                System.out.print("\nEnter your choice: ");
                choice = scanner.nextInt();

                switch (choice) {
                    case 1: 
                        // Creating a new student (ID & Password)
                        System.out.print("\nEnter Student ID: ");
                        String studentId = scanner.next();

                        System.out.print("Enter Student Password: ");
                        String studentPassword = scanner.next();

                        if (userDatabase.containsKey(studentId)) {
                            System.out.println("Username already exists. Please choose a different username.");
                        } else {
                            userDatabase.put(studentId, new Function.UserInfo(studentPassword, "student"));
                            System.out.println("Registration successful!");
                            
                            admin.createStudent(studentId, studentPassword);
                            Function.saveUserData(userDatabase);
                        }
                        break;

                    case 2:
                        // Creating a new lecturer (ID & Password)
                        System.out.print("\nEnter Lecturer ID: ");
                        String lecturerId = scanner.next();

                        System.out.print("Enter Lecturer Password: ");
                        String lecturerPassword = scanner.next();

                        if (userDatabase.containsKey(lecturerId)) {
                            System.out.println("Username already exists. Please choose a different username.");
                        } else {
                            userDatabase.put(lecturerId, new Function.UserInfo(lecturerPassword, "lecturer"));
                            System.out.println("Registration successful!");
                            
                            admin.createLecturer(lecturerId, lecturerPassword);
                            Function.saveUserData(userDatabase);
                        }
                        break;

                    case 3:
                        // Creating a new course (ID & Prerequisite)
                        System.out.print("\nEnter Course Code: ");
                        String courseId = scanner.next();

                        if (courseDatabase.containsKey(courseId)) {
                            System.out.println("Course already exists.");
                        } else {
                            System.out.print("Enter Prerequisites (space-separated): ");
                            scanner.nextLine();  // Consume the newline character
                            String prerequisitesInput = scanner.nextLine();
                        
                            if (courseDatabase.containsKey(prerequisitesInput) || prerequisitesInput.equals("Nil")) {
                            // Split the input into individual prerequisites
                            List<String> prerequisites = Arrays.asList(prerequisitesInput.split("\\s+"));
                        
                            int credit = 0;
                            int creditRequired = 0;
                            boolean validCredit = false;
                        
                            while (!validCredit) {
                                try {
                                    System.out.print("Enter Course Credit: ");
                                    credit = scanner.nextInt();
                                    System.out.print("Enter Credit Required: ");
                                    creditRequired = scanner.nextInt();
                                    validCredit = true;

                                    courseDatabase.put(courseId, new Function.CourseCredit(prerequisites, credit, creditRequired));
                                    System.out.println("Registration successful !!");
                    
                                    admin.createCourse(courseId, prerequisites, credit, creditRequired);
                                    Function.saveCourseData(courseDatabase);
                                
                                    } catch (java.util.InputMismatchException e) {
                                        System.out.println("Invalid input. Please enter a valid integer for the credit.\n");
                                        scanner.nextLine(); // Consume the invalid input
                                        break;
                                    }
                                }
                            } else {
                                System.out.println("Prerequisites Course does not exists.");
                            }
                        }   
                        break;
                    
                    case 4:
                        // Assigning a course to a lecturer
                        System.out.print("\nEnter the Trimester (1-3): ");
                        int trimesterOfCourse;
                        // Input validation loop
                        while (true) {
                            try {
                                trimesterOfCourse = scanner.nextInt();
                                // Check if the input is within the valid range
                                if (trimesterOfCourse >= 1 && trimesterOfCourse <= 3) {
                                    System.out.print("Enter Course Code: ");
                                    String courseIdForAssignment = scanner.next();
                                
                                    System.out.print("Enter Lecturer ID to assign: ");
                                    String lecturerIdForAssignment = scanner.next();

                                    if (lecturerDatabase.containsKey(lecturerIdForAssignment) && lecturerDatabase.get(lecturerIdForAssignment).stream()
                                            .anyMatch(info -> info.getCourse().equalsIgnoreCase(courseIdForAssignment) && info.getTrimester() == trimesterOfCourse)) {
                                    System.out.println("Already Register Before.");
                                    break;
                                    }
                                
                                    if (courseDatabase.containsKey(courseIdForAssignment) && userDatabase.containsKey(lecturerIdForAssignment)) {
                                        System.out.println("Registration successful !!");
                                
                                        if (lecturerDatabase.containsKey(lecturerIdForAssignment)) {
                                            // If the lecturer already has assignments, add the new assignment to the existing list
                                            lecturerDatabase.get(lecturerIdForAssignment).add(new Function.CourseInfo(courseIdForAssignment, trimesterOfCourse));
                                        } else {
                                            // If no assignments yet, create a new list and add the assignment
                                            List<Function.CourseInfo> assignments = new ArrayList<>();
                                            assignments.add(new Function.CourseInfo(courseIdForAssignment, trimesterOfCourse));
                                            lecturerDatabase.put(lecturerIdForAssignment, assignments);
                                        }
                    
                                        Function.saveLecturerData(lecturerDatabase);
                                    } else {
                                        System.out.println("Course Code or Lecturer ID does not exist !!");
                                    } break;

                                } else {
                                    System.out.println("Invalid input. Please enter a value between 1 and 3.");
                                    break;
                                }

                            } catch (java.util.InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid integer for the trimester.");
                                scanner.nextLine(); // Consume the invalid input
                                break;
                            }
                        } 
                        break;       

                    case 5:
                        // Viewing students assigned to a course
                        System.out.print("Enter Trimester (1-3): ");
                        int trimesterForReview;

                        // Input validation loop
                        while (true) {
                            try {
                                trimesterForReview = scanner.nextInt();
                                // Check if the input is within the valid range
                                if (trimesterForReview >= 1 && trimesterForReview <= 3) {
                                    System.out.print("Enter Course Code to view: ");
                                    String courseIdForReview = scanner.next();

                                    if (courseDatabase.containsKey(courseIdForReview)) {
                                        Function.displayStudentData("database/student_data.txt", trimesterForReview, courseIdForReview);
                                    } else {
                                        System.out.println("Course Code does not exist !!");
                                    } break;

                                    } else {
                                        System.out.println("Invalid input. Please enter a value between 1 and 3.");
                                        break;
                                    }

                            } catch (java.util.InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid integer for the trimester.");
                                scanner.nextLine(); // Consume the invalid input
                                break;
                            }
                        }
                        break;

                    case 6:
                        // Viewing students assigned to a course
                        System.out.print("Enter Trimester (1-3): ");
                        // Input validation loop
                        while (true) {
                            try {
                                trimesterForReview = scanner.nextInt();
                                // Check if the input is within the valid range
                                if (trimesterForReview >= 1 && trimesterForReview <= 3) {
                                    System.out.print("Enter Course Code to view: ");
                                    String courseIdForReview = scanner.next();

                                    if (courseDatabase.containsKey(courseIdForReview)) {
                                        Function.displayStudentData("database/lecturer_data.txt", trimesterForReview, courseIdForReview);
                                    } else {
                                        System.out.println("Course Code does not exist !!");
                                    } break;

                                    } else {
                                        System.out.println("Invalid input. Please enter a value between 1 and 3.");
                                        break;
                                    }

                            } catch (java.util.InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid integer for the trimester.");
                                scanner.nextLine(); // Consume the invalid input
                                break;
                            }
                        }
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
