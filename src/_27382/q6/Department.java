package _27382.q6;

public class Department extends Organization {

    private String deptName;
    private String deptCode;

    public Department(int id, String createdDate, String updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail);

        if (deptCode.length() < 3) throw new IllegalArgumentException("Dept code must be ≥ 3 chars");
        if (deptName.isEmpty())
            throw new IllegalArgumentException("Names cannot be empty");


        this.deptName = deptName;
        this.deptCode = deptCode;
    }



    public String getDeptName() {
        return deptName;
    }


    public String getDeptCode() {
        return deptCode;
    }


}
