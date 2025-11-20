package _27382.q3;

public class TaxPayer extends TaxCategory {

    private String tin;
    private String taxpayerName;
    private String address;

    public TaxPayer(int id, String createdDate, String updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address) {

        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code);

        this.tin = tin;
        this.taxpayerName = taxpayerName;
        this.address = address;
    }

    public String getTin() { return tin; }
    public String getTaxpayerName() { return taxpayerName; }
    public String getAddress() { return address; }
}
