package _27382.q4;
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

        // ===================== ORGANIZATION ======================
        System.out.print("Enter Organization Name: ");
        String orgName = sc.nextLine();

        System.out.print("Enter Organization Address: ");
        String address = sc.nextLine();

        String contactEmail;
        while (true) {
            System.out.print("Enter Contact Email: ");
            contactEmail = sc.nextLine();
            if (contactEmail.contains("@")) break;
            System.out.println("Invalid email! Try again.");
        }

        // ===================== DEPARTMENT ======================
        System.out.print("Enter Department Name: ");
        String deptName = sc.nextLine();

        String deptCode;
        while (true) {
            System.out.print("Enter Department Code (min 3 chars): ");
            deptCode = sc.nextLine();
            if (deptCode.length() >= 3) break;
            System.out.println("Invalid code! Try again.");
        }

        // ===================== SUPPLIER ======================
        System.out.print("Enter Supplier Name: ");
        String supplierName = sc.nextLine();

        String supplierTIN;
        while (true) {
            System.out.print("Enter Supplier TIN (9 digits): ");
            supplierTIN = sc.nextLine();
            if (supplierTIN.matches("\\d{9}")) break;
            System.out.println("Invalid TIN! Must be 9 digits.");
        }

        String contact;
        while (true) {
            System.out.print("Enter Supplier Contact (10 digits): ");
            contact = sc.nextLine();
            if (contact.matches("\\d{10}")) break;
            System.out.println("Invalid contact! Must be 10 digits.");
        }

        // ===================== PRODUCT ======================
        System.out.print("Enter Product Name: ");
        String productName = sc.nextLine();

        double unitPrice;
        do {
            System.out.print("Enter Unit Price (>0): ");
            unitPrice = sc.nextDouble();
        } while (unitPrice <= 0);

        int quantity;
        do {
            System.out.print("Enter Product Quantity (>=0): ");
            quantity = sc.nextInt();
        } while (quantity < 0);

        sc.nextLine();

        // ===================== PURCHASE ORDER ======================
        System.out.print("Enter PO Number: ");
        String poNumber = sc.nextLine();

        System.out.print("Enter Order Date: ");
        String orderDate = sc.nextLine();

        double totalAmount;
        do {
            System.out.print("Enter Total Order Amount (>0): ");
            totalAmount = sc.nextDouble();
        } while (totalAmount <= 0);

        sc.nextLine();

        // ===================== DELIVERY ======================
        System.out.print("Enter Delivery Date: ");
        String deliveryDate = sc.nextLine();

        System.out.print("Enter Delivered By: ");
        String deliveredBy = sc.nextLine();

        // ===================== INSPECTION ======================
        System.out.print("Enter Inspector Name: ");
        String inspectorName = sc.nextLine();

        String status;
        while (true) {
            System.out.print("Enter Inspection Status (Passed/Failed): ");
            status = sc.nextLine();
            if (status.equalsIgnoreCase("Passed") || status.equalsIgnoreCase("Failed")) break;
            System.out.println("Invalid! Enter Passed or Failed.");
        }

        System.out.print("Enter Inspection Remarks: ");
        String remarks = sc.nextLine();

        // ===================== INVOICE ======================
        System.out.print("Enter Invoice Number: ");
        String invoiceNo = sc.nextLine();

        double invoiceAmount;
        do {
            System.out.print("Enter Invoice Amount (>0): ");
            invoiceAmount = sc.nextDouble();
        } while (invoiceAmount <= 0);

        sc.nextLine();

        // ===================== PROCUREMENT REPORT ======================
        System.out.print("Enter Report Date: ");
        String reportDate = sc.nextLine();

        System.out.print("Enter Report Summary: ");
        String summary = sc.nextLine();

        // ===================== OBJECT CREATION ======================
        ProcurementReport pr = new ProcurementReport(
                id, createdDate, updatedDate,
                orgName, address, contactEmail,
                deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy,
                inspectorName, status, remarks,
                invoiceNo, invoiceAmount,
                reportDate, summary
        );

        // ===================== DISPLAY SECTION ======================
        System.out.println("\n=====================================");
        System.out.println("          PROCUREMENT REPORT");
        System.out.println("=====================================\n");

        System.out.println("ID: " + pr.getId());
        System.out.println("Created Date: " + pr.getCreatedDate());
        System.out.println("Updated Date: " + pr.getUpdatedDate());

        System.out.println("Organization: " + pr.getOrgName());
        System.out.println("Address: " + pr.getAddress());
        System.out.println("Contact Email: " + pr.getContactEmail());

        System.out.println("Department: " + pr.getDeptName());
        System.out.println("Department Code: " + pr.getDeptCode());

        System.out.println("Supplier Name: " + pr.getSupplierName());
        System.out.println("Supplier TIN: " + pr.getSupplierTIN());
        System.out.println("Supplier Contact: " + pr.getContact());

        System.out.println("Product Name: " + pr.getProductName());
        System.out.println("Unit Price: " + pr.getUnitPrice());
        System.out.println("Quantity: " + pr.getQuantity());

        System.out.println("PO Number: " + pr.getPoNumber());
        System.out.println("Order Date: " + pr.getOrderDate());
        System.out.println("Total Amount: " + pr.getTotalAmount());

        System.out.println("Delivery Date: " + pr.getDeliveryDate());
        System.out.println("Delivered By: " + pr.getDeliveredBy());

        System.out.println("Inspector Name: " + pr.getInspectorName());
        System.out.println("Status: " + pr.getStatus());
        System.out.println("Remarks: " + pr.getRemarks());

        System.out.println("Invoice Number: " + pr.getInvoiceNo());
        System.out.println("Invoice Amount: " + pr.getInvoiceAmount());

        System.out.println("Report Date: " + pr.getReportDate());
        System.out.println("Summary: " + pr.getSummary());

        System.out.println("\nTotal Calculation: " + pr.calculateTotal());
        System.out.println("=========== END ===========");
        System.out.println("\n  ID: 27382 ");

    }




}
