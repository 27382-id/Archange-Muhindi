package _27382.q6;

import java.util.Scanner;

public class Main {


        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            int id;
            while (true) {
                System.out.print("ID (>0): ");
                if (sc.hasNextInt()) {
                    id = sc.nextInt();
                    sc.nextLine();
                    if (id > 0) break;
                } else {
                    sc.nextLine(); // clear invalid input
                }
                System.out.println("Invalid input. Please enter a number greater than 0.");
            }

            System.out.print("Created Date: ");
            String createdDate = sc.nextLine();

            System.out.print("Updated Date: ");
            String updatedDate = sc.nextLine();

            System.out.print("Organization Name: ");
            String orgName = sc.nextLine();

            String orgCode;
            while (true) {
                System.out.print("Organization Code (>=3 characters): ");
                orgCode = sc.nextLine();
                if (orgCode.length() >= 3) break;
                System.out.println("Invalid input. Must be at least 3 characters.");
            }

            String rssb;
            while (true) {
                System.out.print("RSSB Number (8 digits): ");
                rssb = sc.nextLine();
                if (rssb.matches("\\d{8}")) break;
                System.out.println("Invalid input. Must be exactly 8 digits.");
            }

            String email;
            while (true) {
                System.out.print("Organization Email: ");
                email = sc.nextLine();
                if (email.contains("@")) break;
                System.out.println("Invalid input. Must contain '@'.");
            }

            System.out.print("Department Name: ");
            String deptName = sc.nextLine();

            String deptCode;
            while (true) {
                System.out.print("Department Code (>=3 characters): ");
                deptCode = sc.nextLine();
                if (deptCode.length() >= 3) break;
                System.out.println("Invalid input. Must be at least 3 characters.");
            }

            System.out.print("Manager Name: ");
            String managerName = sc.nextLine();

            int empID;
            while (true) {
                System.out.print("Employee ID (>=1000): ");
                if (sc.hasNextInt()) {
                    empID = sc.nextInt();
                    sc.nextLine();
                    if (empID >= 1000) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid input. Employee ID must be >= 1000.");
            }

            System.out.print("Full Name: ");
            String fullName = sc.nextLine();

            System.out.print("Position: ");
            String position = sc.nextLine();

            double baseSalary;
            while (true) {
                System.out.print("Base Salary (>0): ");
                if (sc.hasNextDouble()) {
                    baseSalary = sc.nextDouble();
                    sc.nextLine();
                    if (baseSalary > 0) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid input. Base Salary must be greater than 0.");
            }

            boolean registered;
            while (true) {
                System.out.print("RSSB Registered (true/false): ");
                if (sc.hasNextBoolean()) {
                    registered = sc.nextBoolean();
                    sc.nextLine();
                    break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid input. Enter true or false.");
            }

            int month;
            while (true) {
                System.out.print("Month (1-12): ");
                if (sc.hasNextInt()) {
                    month = sc.nextInt();
                    sc.nextLine();
                    if (month >= 1 && month <= 12) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid input. Month must be between 1 and 12.");
            }

            int year;
            while (true) {
                System.out.print("Year (>=2000): ");
                if (sc.hasNextInt()) {
                    year = sc.nextInt();
                    sc.nextLine();
                    if (year >= 2000) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid input. Year must be >= 2000.");
            }

            System.out.print("Start Date: ");
            String startDate = sc.nextLine();

            System.out.print("End Date: ");
            String endDate = sc.nextLine();

            double transport;
            while (true) {
                System.out.print("Transport Allowance (>0): ");
                if (sc.hasNextDouble()) {
                    transport = sc.nextDouble();
                    sc.nextLine();
                    if (transport > 0) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid input. Transport allowance must be >0.");
            }

            double housing;
            while (true) {
                System.out.print("Housing Allowance (>0): ");
                if (sc.hasNextDouble()) {
                    housing = sc.nextDouble();
                    sc.nextLine();
                    if (housing > 0) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid input. Housing allowance must be >0.");
            }

            double paye;
            while (true) {
                System.out.print("PAYE Tax (>0): ");
                if (sc.hasNextDouble()) {
                    paye = sc.nextDouble();
                    sc.nextLine();
                    if (paye >= 0) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid input. PAYE must be >=0.");
            }

            double loan;
            while (true) {
                System.out.print("Loan Deduction (>0): ");
                if (sc.hasNextDouble()) {
                    loan = sc.nextDouble();
                    sc.nextLine();
                    if (loan >= 0) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid input. Loan must be >=0.");
            }

            double oHours;
            while (true) {
                System.out.print("Overtime Hours (>0): ");
                if (sc.hasNextDouble()) {
                    oHours = sc.nextDouble();
                    sc.nextLine();
                    if (oHours >= 0) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid input. Overtime hours must be >=0.");
            }

            double oRate;
            while (true) {
                System.out.print("Overtime Rate (>0): ");
                if (sc.hasNextDouble()) {
                    oRate = sc.nextDouble();
                    sc.nextLine();
                    if (oRate >= 0) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid input. Overtime rate must be >=0.");
            }

            double bonus;
            while (true) {
                System.out.print("Bonus (>0): ");
                if (sc.hasNextDouble()) {
                    bonus = sc.nextDouble();
                    sc.nextLine();
                    if (bonus >= 0) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid input. Bonus must be >=0.");
            }

            System.out.print("Payslip Number: ");
            String slipNo = sc.nextLine();

            System.out.print("Issue Date: ");
            String issueDate = sc.nextLine();

            // Assuming your classes PayrollPeriod, SalaryStructure, Allowance, Deduction, Payroll, Payslip exist

            PayrollPeriod p = new PayrollPeriod(
                    id, createdDate, updatedDate,
                    orgName, orgCode, rssb, email,
                    deptName, deptCode,
                    empID, fullName, position, baseSalary, registered,
                    month, year, startDate, endDate
            );

            SalaryStructure st = new SalaryStructure(baseSalary, transport, housing);
            Allowance al = new Allowance(oHours, oRate, bonus);
            Deduction d = new Deduction(baseSalary, paye, loan);



            double gross = baseSalary + transport + housing + (oHours * oRate) + bonus;
            double totalDed = d.getRssbContribution() + paye + loan;
            Payroll payroll = new Payroll(0,0,0);

            PaySlip slip = new PaySlip(slipNo,issueDate);


            System.out.println("\n===== ALL INSERTED DATA =====");
            System.out.println("ID: " + id);
            System.out.println("Created Date: " + createdDate);
            System.out.println("Updated Date: " + updatedDate);
            System.out.println("Organization Name: " + orgName);
            System.out.println("Organization Code: " + orgCode);
            System.out.println("RSSB Number: " + rssb);
            System.out.println("Organization Email: " + email);
            System.out.println("Department Name: " + deptName);
            System.out.println("Department Code: " + deptCode);
            System.out.println("Manager Name: " + managerName);
            System.out.println("Employee ID: " + empID);
            System.out.println("Full Name: " + fullName);
            System.out.println("Position: " + position);
            System.out.println("Base Salary: " + baseSalary);
            System.out.println("RSSB Registered: " + registered);
            System.out.println("Month: " + month);
            System.out.println("Year: " + year);
            System.out.println("Period Start Date: " + startDate);
            System.out.println("Period End Date: " + endDate);
            System.out.println("Basic Pay: " + baseSalary);
            System.out.println("Transport Allowance: " + transport);
            System.out.println("Housing Allowance: " + housing);
            System.out.println("PAYE Tax: " + paye);
            System.out.println("Loan Deduction: " + loan);
            System.out.println("Overtime Hours: " + oHours);
            System.out.println("Overtime Rate: " + oRate);
            System.out.println("Bonus: " + bonus);
            System.out.println("Payslip Number: " + slipNo);
            System.out.println("Issue Date: " + issueDate);



            System.out.println("\n===== GENERATED PAYSLIP =====");
            slip.generatePayslip(payroll);


            System.out.println("\n=== ID: 27382 ===");

            sc.close();





        }
}
