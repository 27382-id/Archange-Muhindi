package _27382.q6;



public class Payroll  {

private double grossSalary;
private double totalDeductions;
private double netSalary;

    public Payroll(double grossSalary, double totalDeductions, double netSalary) {
        this.grossSalary = grossSalary;
        this.totalDeductions = totalDeductions;
        this.netSalary = grossSalary - totalDeductions;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public double getTotalDeductions() {
        return totalDeductions;
    }

    public double getNetSalary() {
        return netSalary;
    }
}





































