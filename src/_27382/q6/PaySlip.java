package _27382.q6;

public class PaySlip {
    private String payslipNumber;
    private String issueDate;

    public PaySlip(String payslipNumber, String issueDate) {
        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }

    public void generatePayslip(Payroll payroll) {
        System.out.println("Payslip Number: " + payslipNumber);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("Gross Salary: " + payroll.getGrossSalary());
        System.out.println("Total Deductions: " + payroll.getTotalDeductions());
        System.out.println("Net Salary: " + payroll.getNetSalary());
    }


}
























