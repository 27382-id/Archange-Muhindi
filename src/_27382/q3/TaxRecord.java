package _27382.q3;

public class TaxRecord extends Payment {

    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, String createdDate, String updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     String assessmentDate, double assessedTax,
                     String paymentDate, double paymentAmount,
                     String receiptNo, double totalTax) {

        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome,
                assessmentDate, assessedTax,
                paymentDate, paymentAmount);

        this.receiptNo = receiptNo;
        this.totalTax = totalTax;


    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public double getTotalTax() {
        return totalTax;
    }
    public double computeTax() {
        return totalTax;
    }

}
