package _27382.q4;

public class ProcurementReport extends Invoice {

    private String reportDate;
    private String summary;

    public ProcurementReport(int id, String createdDate, String updatedDate,
                             String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, String orderDate, double totalAmount,
                             String deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             String reportDate, String summary) {

        super(id, createdDate, updatedDate,
                orgName, address, contactEmail,
                deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy,
                inspectorName, status, remarks,
                invoiceNo, invoiceAmount);

        this.reportDate = reportDate;
        this.summary = summary;
    }

    public String getReportDate() { return reportDate; }
    public String getSummary() { return summary; }

    public double calculateTotal() {
        return getInvoiceAmount();
    }

}
