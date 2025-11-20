package _27382.q3;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ===================== ENTITY ======================
        int id;
        do {
            System.out.print("Enter ID (>0): ");
            id = sc.nextInt();
        } while (id <= 0);

        sc.nextLine();

        System.out.print("Enter Created Date: ");
        String createdDate = sc.nextLine();

        System.out.print("Enter Updated Date: ");
        String updatedDate = sc.nextLine();

        // ===================== TAX AUTHORITY ======================
        System.out.print("Enter Tax Authority Name: ");
        String authorityName = sc.nextLine();

        System.out.print("Enter Region: ");
        String region = sc.nextLine();

        String email;
        while (true) {
            System.out.print("Enter Authority Email: ");
            email = sc.nextLine();
            if (email.contains("@")) break;
            System.out.println("Invalid email! Try again.");
        }

        // ===================== TAX CATEGORY ======================
        System.out.print("Enter Tax Category Name: ");
        String categoryName = sc.nextLine();

        double rate;
        do {
            System.out.print("Enter Tax Rate (>0): ");
            rate = sc.nextDouble();
        } while (rate <= 0);

        sc.nextLine();

        String code;
        while (true) {
            System.out.print("Enter Tax Category Code (min 3 chars): ");
            code = sc.nextLine();
            if (code.length() >= 3) break;
            System.out.println("Invalid code! Try again.");
        }

        // ===================== TAXPAYER ======================
        String tin;
        while (true) {
            System.out.print("Enter Taxpayer TIN (9 digits): ");
            tin = sc.nextLine();
            if (tin.matches("\\d{9}")) break;
            System.out.println("Invalid TIN! Must be 9 digits.");
        }

        System.out.print("Enter Taxpayer Name: ");
        String taxpayerName = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        // ===================== EMPLOYER ======================
        System.out.print("Enter Employer Name: ");
        String employerName = sc.nextLine();

        String employerTIN;
        while (true) {
            System.out.print("Enter Employer TIN (9 digits): ");
            employerTIN = sc.nextLine();
            if (employerTIN.matches("\\d{9}")) break;
            System.out.println("Invalid! Must be 9 digits.");
        }

        String contact;
        while (true) {
            System.out.print("Enter Employer Contact (10 digits): ");
            contact = sc.nextLine();
            if (contact.matches("\\d{10}")) break;
            System.out.println("Invalid! Must be 10 digits.");
        }

        // ===================== EMPLOYEE ======================
        System.out.print("Enter Employee Name: ");
        String employeeName = sc.nextLine();

        double salary;
        do {
            System.out.print("Enter Salary (>0): ");
            salary = sc.nextDouble();
        } while (salary <= 0);

        sc.nextLine();

        String employeeTIN;
        while (true) {
            System.out.print("Enter Employee TIN (9 digits): ");
            employeeTIN = sc.nextLine();
            if (employeeTIN.matches("\\d{9}")) break;
            System.out.println("Invalid! Must be 9 digits.");
        }

        // ===================== TAX DECLARATION ======================
        System.out.print("Enter Declaration Month: ");
        String declarationMonth = sc.nextLine();

        double totalIncome;
        do {
            System.out.print("Enter Total Income (>=0): ");
            totalIncome = sc.nextDouble();
        } while (totalIncome < 0);

        sc.nextLine();

        // ===================== TAX ASSESSMENT ======================
        System.out.print("Enter Assessment Date: ");
        String assessmentDate = sc.nextLine();

        double assessedTax;
        do {
            System.out.print("Enter Assessed Tax (>=0): ");
            assessedTax = sc.nextDouble();
        } while (assessedTax < 0);

        sc.nextLine();

        // ===================== PAYMENT ======================
        System.out.print("Enter Payment Date: ");
        String paymentDate = sc.nextLine();

        double paymentAmount;
        do {
            System.out.print("Enter Payment Amount (>0): ");
            paymentAmount = sc.nextDouble();
        } while (paymentAmount <= 0);

        sc.nextLine();

        // ===================== TAX RECORD ======================
        System.out.print("Enter Receipt Number: ");
        String receiptNo = sc.nextLine();

        double totalTax;
        do {
            System.out.print("Enter Total Tax Amount (>=0): ");
            totalTax = sc.nextDouble();
        } while (totalTax < 0);


        // ===================== OBJECT CREATION ======================
        TaxRecord record = new TaxRecord(
                id, createdDate, updatedDate,
                authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome,
                assessmentDate, assessedTax,
                paymentDate, paymentAmount,
                receiptNo, totalTax
        );

        // ===================== DISPLAY ALL ENTERED VALUES ======================
        System.out.println("\n===============================");
        System.out.println("      TAX RECORD SUMMARY");
        System.out.println("===============================\n");

        System.out.println("ID: " + record.getId());
        System.out.println("Created Date: " + record.getCreatedDate());
        System.out.println("Updated Date: " + record.getUpdatedDate());

        System.out.println("Authority Name: " + record.getAuthorityName());
        System.out.println("Region: " + record.getRegion());
        System.out.println("Email: " + record.getEmail());

        System.out.println("Category Name: " + record.getCategoryName());
        System.out.println("Rate: " + record.getRate());
        System.out.println("Code: " + record.getCode());

        System.out.println("Taxpayer TIN: " + record.getTin());
        System.out.println("Taxpayer Name: " + record.getTaxpayerName());
        System.out.println("Address: " + record.getAddress());

        System.out.println("Employer Name: " + record.getEmployerName());
        System.out.println("Employer TIN: " + record.getEmployerTIN());
        System.out.println("Employer Contact: " + record.getContact());

        System.out.println("Employee Name: " + record.getEmployeeName());
        System.out.println("Employee Salary: " + record.getSalary());
        System.out.println("Employee TIN: " + record.getEmployeeTIN());

        System.out.println("Declaration Month: " + record.getDeclarationMonth());
        System.out.println("Total Income: " + record.getTotalIncome());

        System.out.println("Assessment Date: " + record.getAssessmentDate());
        System.out.println("Assessed Tax: " + record.getAssessedTax());

        System.out.println("Payment Date: " + record.getPaymentDate());
        System.out.println("Payment Amount: " + record.getPaymentAmount());

        System.out.println("Receipt Number: " + record.getReceiptNo());
        System.out.println("Total Tax: " + record.getTotalTax());

        System.out.println("\nComputed Tax: " + record.computeTax());
        System.out.println(" END ");
        System.out.println("\n ID: 27382 ");
    }


}
