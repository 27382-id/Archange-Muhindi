package _27382.q5;

public class AttendanceRecord extends ClassSession {

    private String studentID;
    private String sessionID;
    private String status;

    public AttendanceRecord(int id, String createdDate, String updatedDate,
                            String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, String studentIDMain, int age,
                            String sessionDate, String topic,
                            String studentID, String sessionID, String status) {

        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentIDMain, age,
                sessionDate, topic);

        if (!status.equals("Present") && !status.equals("Absent"))
            throw new IllegalArgumentException("Status must be Present/Absent");

        this.studentID = studentID;
        this.sessionID = sessionID;
        this.status = status;
    }

    public String getAttendanceStudentID() { return studentID; }
    public String getSessionID() { return sessionID; }
    public String getStatus() { return status; }

}
