import java.util.Map;
import java.util.Scanner;

/**
 * LoginSystem class handles user authentication and directs the user to the respective system based on their user type.
 * It prompts the user to enter a username and password, validates the credentials, and opens the corresponding system.
 */

public class Main {
    public static void main(String[] args) {
        // Load user data from the database
        Map<String, Function.UserInfo> userDatabase = Function.loadUserData();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("\n!!! WELCOME TO OUR TEAMS ASSIGNMENT SYSTEM !!!");

            while (true) {
                // Prompt the user for login credentials
                System.out.print("Enter username: ");
                String loginUsername = scanner.next();

                System.out.print("Enter password: ");
                String loginPassword = scanner.next();

                // Retrieve user information based on the entered username
                Function.UserInfo userInfo = userDatabase.get(loginUsername);

                // Validate user credentials
                if (userInfo != null && userInfo.getPassword().equals(loginPassword)) {
                    System.out.println("Login successful !! User type: " + userInfo.getUserType());

                    // Open the corresponding system based on the user type
                    switch (userInfo.getUserType()) {
                        case "admin":
                            Function.openAdminSystem();
                            break;
                        case "student":
                            Function.openStudentSystem();
                            break;
                        case "lecturer":
                            Function.openLecturerSystem();
                            break;
                    }

                    // Break out of the loop if login is successful
                    break;
                } else {
                    System.out.println("Invalid username or password. Please try again.\n");
                }
            }
        }
    }
}