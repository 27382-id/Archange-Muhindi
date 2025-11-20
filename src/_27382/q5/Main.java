package _27382.q5;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int id;
        while (true) {
            System.out.print("Enter ID (>0): ");
            id = sc.nextInt();
            if (id > 0) break;
            System.out.println("Invalid. Try again.");
        }
        sc.nextLine();

        System.out.print("Created Date: ");
        String createdDate = sc.nextLine();

        System.out.print("Updated Date: ");
        String updatedDate = sc.nextLine();

        System.out.print("Institution Name: ");
        String instName = sc.nextLine();

        String instCode;
        while (true) {
            System.out.print("Institution Code (>=3): ");
            instCode = sc.nextLine();
            if (instCode.length() >= 3) break;
            System.out.println("Invalid. Try again.");
        }

        System.out.print("Institution Address: ");
        String instAddress = sc.nextLine();

        System.out.print("Department Name: ");
        String deptName = sc.nextLine();

        System.out.print("Department Head: ");
        String deptHead = sc.nextLine();

        System.out.print("Course Name: ");
        String courseName = sc.nextLine();

        System.out.print("Course Code: ");
        String courseCode = sc.nextLine();

        int credits;
        while (true) {
            System.out.print("Credits (>0): ");
            credits = sc.nextInt();
            if (credits > 0) break;
            System.out.println("Invalid. Try again.");
        }
        sc.nextLine();

        System.out.print("Instructor Name: ");
        String instInstructor = sc.nextLine();

        String email;
        while (true) {
            System.out.print("Instructor Email: ");
            email = sc.nextLine();
            if (email.contains("@")) break;
            System.out.println("Invalid. Try again.");
        }

        String phone;
        while (true) {
            System.out.print("Instructor Phone (10 digits): ");
            phone = sc.nextLine();
            if (phone.length() == 10) break;
            System.out.println("Invalid. Try again.");
        }

        System.out.print("Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Student ID: ");
        String studentID = sc.nextLine();

        int age;
        while (true) {
            System.out.print("Student Age (>0): ");
            age = sc.nextInt();
            if (age > 0) break;
            System.out.println("Invalid. Try again.");
        }
        sc.nextLine();

        System.out.print("Session Date: ");
        String sessionDate = sc.nextLine();

        System.out.print("Session Topic: ");
        String topic = sc.nextLine();

        System.out.print("Attendance StudentID: ");
        String attSID = sc.nextLine();

        System.out.print("Session ID: ");
        String sessionID = sc.nextLine();

        String status;
        while (true) {
            System.out.print("Attendance Status (Present/Absent): ");
            status = sc.nextLine();
            if (status.equals("Present") || status.equals("Absent")) break;
            System.out.println("Invalid. Try again.");
        }

        AttendanceRecord record = new AttendanceRecord(
                id, createdDate, updatedDate,
                instName, instCode, instAddress,
                deptName, deptHead,
                courseName, courseCode, credits,
                instInstructor, email, phone,
                studentName, studentID, age,
                sessionDate, topic,
                attSID, sessionID, status
        );

        int totalPresent = status.equals("Present") ? 1 : 0;
        int totalAbsent = status.equals("Absent") ? 1 : 0;

        AttendanceSummary summary = new AttendanceSummary("Today", totalPresent, totalAbsent);

        System.out.println("\n===== ALL INSERTED DATA =====");

        System.out.println("ID: " + id);
        System.out.println("Created Date: " + createdDate);
        System.out.println("Updated Date: " + updatedDate);

        System.out.println("Institution Name: " + instName);
        System.out.println("Institution Code: " + instCode);
        System.out.println("Institution Address: " + instAddress);

        System.out.println("Department Name: " + deptName);
        System.out.println("Department Head: " + deptHead);

        System.out.println("Course Name: " + courseName);
        System.out.println("Course Code: " + courseCode);
        System.out.println("Credits: " + credits);

        System.out.println("Instructor Name: " + instInstructor);
        System.out.println("Instructor Email: " + email);
        System.out.println("Instructor Phone: " + phone);

        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + studentID);
        System.out.println("Student Age: " + age);

        System.out.println("Session Date: " + sessionDate);
        System.out.println("Session Topic: " + topic);

        System.out.println("Attendance Student ID: " + attSID);
        System.out.println("Attendance Session ID: " + sessionID);
        System.out.println("Attendance Status: " + status);

        System.out.println("\n===== SUMMARY =====");
        summary.display();
        System.out.println("\n  ID: 27382 ");


























    }
}


