package _27382.q1;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int id;
        do {
            System.out.print("Enter ID (>0): ");
            id = sc.nextInt();
        } while (id <= 0);

        sc.nextLine(); // clear buffer

        System.out.print("Enter Created Date: ");
        String createdDate = sc.nextLine();

        System.out.print("Enter Updated Date: ");
        String updatedDate = sc.nextLine();

        System.out.print("Enter Warehouse Name: ");
        String warehouseName = sc.nextLine();

        System.out.print("Enter Warehouse Location: ");
        String location = sc.nextLine();

        String contact;
        while (true) {
            System.out.print("Enter Contact Number (10 digits): ");
            contact = sc.nextLine();
            if (contact.matches("\\d{10}")) break;
            System.out.println("Invalid! Must be exactly 10 digits.");
        }

        System.out.print("Enter Category Name: ");
        String categoryName = sc.nextLine();

        String categoryCode;
        while (true) {
            System.out.print("Enter Category Code (min 3 chars): ");
            categoryCode = sc.nextLine();
            if (categoryCode.length() >= 3) break;
            System.out.println("Invalid! Code must be at least 3 characters.");
        }

        System.out.print("Enter Supplier Name: ");
        String supplierName = sc.nextLine();

        String supplierEmail;
        while (true) {
            System.out.print("Enter Supplier Email: ");
            supplierEmail = sc.nextLine();
            if (supplierEmail.contains("@")) break;
            System.out.println("Invalid Email! Try again.");
        }

        String supplierPhone;
        while (true) {
            System.out.print("Enter Supplier Phone (10 digits): ");
            supplierPhone = sc.nextLine();
            if (supplierPhone.matches("\\d{10}")) break;
            System.out.println("Invalid phone! Must be 10 digits.");
        }

        System.out.print("Enter Product Name: ");
        String productName = sc.nextLine();

        double unitPrice;
        do {
            System.out.print("Enter Unit Price (>0): ");
            unitPrice = sc.nextDouble();
        } while (unitPrice <= 0);

        int stockLimit;
        do {
            System.out.print("Enter Stock Limit (>=0): ");
            stockLimit = sc.nextInt();
        } while (stockLimit < 0);

        int quantityAvailable;
        do {
            System.out.print("Enter Quantity Available (>=0): ");
            quantityAvailable = sc.nextInt();
        } while (quantityAvailable < 0);

        int reorderLevel;
        do {
            System.out.print("Enter Reorder Level (>=0): ");
            reorderLevel = sc.nextInt();
        } while (reorderLevel < 0);

        StockItem item = new StockItem(
                id, createdDate, updatedDate,
                warehouseName, location, contact,
                categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                quantityAvailable, reorderLevel
        );

        // DISPLAY ALL VALUES ENTERED
        System.out.println("\n===== USER INPUT SUMMARY =====");
        System.out.println("ID: " + item.getId());
        System.out.println("Created Date: " + item.getCreatedDate());
        System.out.println("Updated Date: " + item.getUpdatedDate());
        System.out.println("Warehouse Name: " + item.getWarehouseName());
        System.out.println("Location: " + item.getLocation());
        System.out.println("Contact Number: " + item.getContactNumber());
        System.out.println("Category Name: " + item.getCategoryName());
        System.out.println("Category Code: " + item.getCategoryCode());
        System.out.println("Supplier Name: " + item.getSupplierName());
        System.out.println("Supplier Email: " + item.getSupplierEmail());
        System.out.println("Supplier Phone: " + item.getSupplierPhone());
        System.out.println("Product Name: " + item.getProductName());
        System.out.println("Unit Price: " + item.getUnitPrice());
        System.out.println("Stock Limit: " + item.getStockLimit());
        System.out.println("Quantity Available: " + item.getQuantityAvailable());
        System.out.println("Reorder Level: " + item.getReorderLevel());
        System.out.println("\n=== ID: 27382 ===");


    }
}
