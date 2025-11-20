package _27382.q6;

public class Employee extends Department {

    private int employeeID;
    private String fullName;
    private String position;
    private double baseSalary;
    private boolean rssbRegistered;


    public Employee(int id, String createdDate, String updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode);

        if (employeeID < 1000) throw new IllegalArgumentException("Employee ID ≥ 1000");
        if (baseSalary <= 0) throw new IllegalArgumentException("Base salary must be > 0");

        this.employeeID = employeeID;
        this.fullName = fullName;
        this.position = position;
        this.baseSalary = baseSalary;
        this.rssbRegistered = rssbRegistered;
    }

    public int getEmployeeID() {
        return employeeID;
    }



    public String getFullName() {
        return fullName;
    }

    public String getPosition() {
        return position;
    }


    public double getBaseSalary() {
        return baseSalary;
    }



    public boolean isRssbRegistered() {
        return rssbRegistered;
    }


}
