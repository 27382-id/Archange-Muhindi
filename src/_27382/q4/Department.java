package _27382.q4;

public class Department extends Organization {

    private String deptName;
    private String deptCode;

    public Department(int id, String createdDate, String updatedDate,
                      String orgName, String address, String contactEmail,
                      String deptName, String deptCode) {

        super(id, createdDate, updatedDate, orgName, address, contactEmail);
        this.deptName = deptName;
        this.deptCode = deptCode;
    }

    public String getDeptName() { return deptName; }
    public String getDeptCode() { return deptCode; }

}
