# Teams Assignment System

Console-based Java app for login and course management using text files.

## What it does
- Role-based login for admin, lecturer, and student accounts stored in `database/user_data.txt`.
- Admin: create students/lecturers, create courses with prerequisites and credits, assign courses to lecturers, and view course rosters.
- Student: self-register courses with prerequisite and credit checks; view their registrations by trimester.
- Lecturer: view students registered for a course.

## Project layout
- `Main.java` entry point that handles login and routes to role menus.
- `Function.java` shared helpers for reading/writing the text databases and validation.
- `AdminSystem.java`, `StudentSystem.java`, `LecturerSystem.java` role-specific menus.
- `database/` files: `user_data.txt` (`id:password:type`), `course_data.txt` (`courseId:prereqs:credit:creditRequired`), `lecturer_data.txt` (`lecturerId:courseId:trimester`), `student_data.txt` (`studentId:courseId:trimester`).

## Run locally
1. Install JDK 8+ and ensure `java` and `javac` are on PATH.
2. From the project root:
   ```
   javac *.java
   java Main
   ```
   Keep the working directory at the project root so the program can read the `database/` files.

## Sample logins
- Admin: `A001` / `123`
- Lecturer: `L001` / `123`
- Student: `S001` / `123`

## Notes
- After any code changes, recompile with `javac *.java` before running.
- Data persists in the text files; edit or clear them if you need a clean slate.
