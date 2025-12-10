import java.nio.file.*;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// The Function class contains static methods for various functionalities used in the system.

public class Function {

    // The UserInfo class represents user information such as password and user type.

    static class UserInfo {
        private String password;
        private String userType;

        public UserInfo(String password, String userType) {
            this.password = password;
            this.userType = userType;
        }

        public String getPassword() {
            return password;
        }

        public String getUserType() {
            return userType;
        }
    }

    // The CourseInfo class represents information about a course, including its ID and trimester.

    static class CourseInfo {
        private String course;
        private int trimester;

        public CourseInfo(String course, int trimester) {
            this.course = course;
            this.trimester = trimester;
        }

        public String getCourse() {
            return course;
        }

        public int getTrimester() {
            return trimester;
        }
    }

    /** The CourseCredit class represents credit-related information for a course,
        including prerequisites, credit hours, and credit requirement. **/

    static class CourseCredit {
        private List<String> preRequisite;
        private int credit;
        private int creditRequired;

        public CourseCredit(List<String> preRequisite2, int credit, int creditRequired) {
            this.preRequisite = preRequisite2;
            this.credit = credit;
            this.creditRequired = creditRequired;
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
    }

    /** Saves user data to the user_data file.
        @param userDatabase The map containing user information. **/

    static void saveUserData(Map<String, UserInfo> userDatabase) {
        try {
            Path filePath = Paths.get("database/user_data.txt");
            // Sort the user entries based on user ID before saving
            List<String> sortedLines = userDatabase.entrySet().stream()
                    .sorted(Comparator.comparing(Map.Entry::getKey))
                    .map(e -> e.getKey() + ":" + e.getValue().getPassword() + ":" + e.getValue().getUserType())
                    .collect(Collectors.toList());
            Files.write(filePath, sortedLines);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Saves course data to the course_data file.
        @param courseDatabase The map containing course information. **/

    static void saveCourseData(Map<String, CourseCredit> courseDatabase) {
        try {
            Path filePath = Paths.get("database/course_data.txt");
            // Sort the course entries based on course ID and then by credit required before saving
            List<String> sortedLines = courseDatabase.entrySet().stream()
                    .sorted(Comparator.comparing(Map.Entry::getKey))
                    .flatMap(entry -> {
                        CourseCredit courseCredit = entry.getValue();
                        return courseCredit.getPreRequisite().stream()
                                .map(prerequisite -> entry.getKey() + ":" + prerequisite + ":" + courseCredit.getCredit() + ":" + courseCredit.getCreditRequired());
                    })
                    .collect(Collectors.toList());
            Files.write(filePath, sortedLines);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Saves lecturer data to the lecturer_data file.
        @param lecturerDatabase The map containing lecturer information. **/

    static void saveLecturerData(Map<String, List<CourseInfo>> lecturerDatabase) {
        try {
            Path filePath = Paths.get("database/lecturer_data.txt");
            // Sort the lecturer entries based on lecturer ID before saving
            List<String> sortedLines = lecturerDatabase.entrySet().stream()
                    .sorted(Comparator.comparing(Map.Entry::getKey))
                    .flatMap(e -> e.getValue().stream()
                            .map(info -> e.getKey() + ":" + info.getCourse() + ":" + info.getTrimester()))
                    .collect(Collectors.toList());
            Files.write(filePath, sortedLines);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Saves student data to the student_data file.
        @param studentDatabase The map containing student information. **/

    static void saveStudentData(Map<String, List<CourseInfo>> studentDatabase) {
        try {
            Path filePath = Paths.get("database/student_data.txt");
            // Sort the lecturer entries based on lecturer ID before saving
            List<String> sortedLines = studentDatabase.entrySet().stream()
                    .sorted(Comparator.comparing(Map.Entry::getKey))
                    .flatMap(e -> e.getValue().stream()
                            .map(info -> e.getKey() + ":" + info.getCourse() + ":" + info.getTrimester()))
                    .collect(Collectors.toList());
            Files.write(filePath, sortedLines);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Loads user data from the user_data file.
        @return The map containing loaded user information. **/

    static Map<String, UserInfo> loadUserData() {
        Map<String, UserInfo> userDatabase = new HashMap<>();

        try {
            // Using java.nio.file.Files.readAllLines method to read from the file
            Path filePath = Paths.get("database/user_data.txt");
            userDatabase = Files.readAllLines(filePath)
                    .stream().map(line -> line.split(":"))
                    .filter(parts -> parts.length == 3)
                    .collect(Collectors.toMap(parts -> parts[0], parts -> new Function.UserInfo(parts[1], parts[2])));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return userDatabase;
    }

    /** Loads course data from the course_data file.
        @return The map containing loaded course information. **/

    static Map<String, CourseCredit> loadCourseData() {
        Map<String, CourseCredit> courseDatabase = new HashMap<>();

        try {
            Path filePath = Paths.get("database/course_data.txt");
            courseDatabase = Files.readAllLines(filePath)
                    .stream().map(line -> line.split(":"))
                    .filter(parts -> parts.length == 4)
                    .collect(Collectors.toMap(parts -> parts[0], parts -> new Function.CourseCredit(Arrays.asList(parts[1].split(",")),Integer.parseInt(parts[2]),Integer.parseInt(parts[3]))));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return courseDatabase;
    }

    /** Loads lecturer data from the lecturer data file.
        @return The map containing loaded lecturer information. **/
    
    static Map<String, List<CourseInfo>> loadLecturerData() {
        Map<String, List<CourseInfo>> lecturerDatabase = new HashMap<>();
    
        try {
            // Using java.nio.file.Files.readAllLines method to read from the file
            Path filePath = Paths.get("database/lecturer_data.txt");
            lecturerDatabase = Files.readAllLines(filePath)
                    .stream().map(line -> line.split(":"))
                    .filter(parts -> parts.length == 3)
                    .collect(Collectors.groupingBy
                    (parts -> parts[0],Collectors.mapping(parts -> new Function.CourseInfo(parts[1], Integer.parseInt(parts[2])), Collectors.toList())));
        } catch (Exception e) {
            e.printStackTrace();
        }
    
        return lecturerDatabase;
    }

    /** Loads student data from the student_data file.
        @return The map containing loaded student information. **/

    static Map<String, List<CourseInfo>> loadStudentData() {
        Map<String, List<CourseInfo>> studentDatabase = new HashMap<>();
    
        try {
            // Using java.nio.file.Files.readAllLines method to read from the file
            Path filePath = Paths.get("database/student_data.txt");
            studentDatabase = Files.readAllLines(filePath)
                    .stream().map(line -> line.split(":"))
                    .filter(parts -> parts.length == 3)
                    .collect(Collectors.groupingBy
                    (parts -> parts[0],Collectors.mapping(parts -> new Function.CourseInfo(parts[1], Integer.parseInt(parts[2])), Collectors.toList())));
        } catch (Exception e) {
            e.printStackTrace();
        }
    
        return studentDatabase;
    }

    /** Displays student data for a specific trimester and course.
        @param filePath The path to the file containing student data.
        @param trimester The trimester to filter student data.
        @param course The course to filter student data. **/

    static void displayStudentData(String filePath, int trimester, String course) {
        try {
            Path path = Paths.get(filePath);
            // Filter lines based on the conditions
            Files.lines(path)
                    .map(line -> line.split(":"))
                    .filter(parts -> parts.length == 3)
                    .filter(parts -> parts[1].equalsIgnoreCase(course) && Integer.parseInt(parts[2].trim()) == trimester)
                    .forEach(parts -> System.out.println("ID: " + parts[0]));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Displays lecturer data for a specific trimester and course.
        @param filePath The path to the file containing lecturer data.
        @param trimester The trimester to filter lecturer data.
        @param course The course to filter lecturer data. **/

    static void displayLecturerData(String filePath, int trimester, String course) {
        try {
            Path path = Paths.get(filePath);
            // Filter lines based on the conditions
            Files.lines(path)
                    .map(line -> line.split(":"))
                    .filter(parts -> parts.length == 3)
                    .filter(parts -> parts[1].equalsIgnoreCase(course) && Integer.parseInt(parts[2].trim()) == trimester)
                    .forEach(parts -> System.out.println("ID: " + parts[0]));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Displays course data for a specific trimester and student.
        @param filePath The path to the file containing course data.
        @param trimester The trimester to filter course data.
        @param id The ID of the student to filter course data. **/

    static void displayCourseData(String filePath, int trimester, String id) {
        try {
            Path path = Paths.get(filePath);
            List<String> lines = Files.readAllLines(path);

            // Initialize total credits to 0
            int totalCredits = 0;

            // Filter lines based on the conditions
            lines.stream()
                    .map(line -> line.split(":"))
                    .filter(parts -> parts.length == 3)
                    .filter(parts -> parts[0].equalsIgnoreCase(id) && Integer.parseInt(parts[2].trim()) == trimester)
                    .forEach(parts -> System.out.println(parts[1]));

            // Check total credits for the trimester
            totalCredits = lines.stream()
                    .map(line -> line.split(":"))
                    .filter(parts -> parts.length == 3)
                    .filter(parts -> parts[0].equalsIgnoreCase(id) && parts[2].trim().equals(String.valueOf(trimester)))
                    .mapToInt(parts -> Integer.parseInt(parts[2].trim())) // Corrected: Use parts[2] for credits
                    .sum();


        // Display a message if total credits are less than 3
            if (totalCredits == 0) {
                System.out.println("Your course credit below minimum. Please register course in this trimester.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Checks if a student meets the prerequisites for a course.
        @param courseId The ID of the course to check prerequisites for.
        @param courseDatabase The map containing course information.
        @param studentDatabase The map containing student information.
        @param studentId The ID of the student to check prerequisites for.
        @return true if the student meets prerequisites, otherwise false. **/

    static boolean checkPrerequisites(String courseId, Map<String, CourseCredit> courseDatabase, Map<String, List<CourseInfo>> studentDatabase, String studentId) {
        CourseCredit courseCredit = courseDatabase.get(courseId);
    
        if (courseCredit == null || courseCredit.getPreRequisite() == null || courseCredit.getPreRequisite().isEmpty() || courseCredit.getPreRequisite().get(0).equalsIgnoreCase("Nil")) {
            return true;
        }
    
        // Split the space-separated prerequisites into individual prerequisites
        List<String> prerequisites = Arrays.asList(courseCredit.getPreRequisite().get(0).split("\\s+"));
    
        // Check if the student has taken all of the prerequisites
        List<CourseInfo> studentCourses = studentDatabase.get(studentId);
    
        if (studentCourses != null) {
            return prerequisites.stream()
                    .allMatch(prerequisite -> studentCourses.stream()
                            .anyMatch(courseInfo -> prerequisite.trim().equalsIgnoreCase(courseInfo.getCourse().trim())));
        }
    
        // Student hasn't taken any of the prerequisites
        return false;
    }    

    /** Checks if a student has exceeded the credit limit for a trimester.
        @param studentDatabase The map containing student information.
        @param courseDatabase The map containing course information.
        @param studentId The ID of the student to check credit limit for.
        @param trimester The trimester to check credit limit for.
        @return true if the student **/
    
    static boolean checkCreditLimit(Map<String, List<Function.CourseInfo>> studentDatabase, Map<String, Function.CourseCredit> courseDatabase, String studentId, int trimester) {
        if (studentDatabase.containsKey(studentId)) {
            int totalCredits = studentDatabase.get(studentId).stream()
                    .filter(info -> info.getTrimester() == trimester)
                    .mapToInt(info -> courseDatabase.get(info.getCourse()).getCredit())
                    .sum();
    
            // Check if the total credits for the trimester exceed the limit
            return totalCredits >= 12;
        }
        // If no registrations yet, student hasn't exceeded the limit
        return false;
    }

    static void openAdminSystem() {
        AdminSystem.main(new String[0]); 
    }

    static void openStudentSystem() {
        StudentSystem.main(new String[0]); 
    }

    static void openLecturerSystem() {
        LecturerSystem.main(new String[0]); 
    }
}


