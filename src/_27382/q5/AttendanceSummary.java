package _27382.q5;

public class AttendanceSummary  {

    private String reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary(String reportDate, int totalPresent, int totalAbsent) {
        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
    }

    public double generateSummary() {
        int totalSessions = totalPresent + totalAbsent;
        if (totalSessions == 0) return 0;
        return (totalPresent * 100.0) / totalSessions;
    }

    public void display() {
        System.out.println("Report Date: " + reportDate);
        System.out.println("Total Present: " + totalPresent);
        System.out.println("Total Absent: " + totalAbsent);
        System.out.println("Attendance Percentage: " + generateSummary() + "%");
    }

}
