package _27382.q4;

public class Supplier extends Department {


        private String supplierName;
        private String supplierTIN;
        private String contact;

        public Supplier(int id, String createdDate, String updatedDate,
                        String orgName, String address, String contactEmail,
                        String deptName, String deptCode,
                        String supplierName, String supplierTIN, String contact) {

            super(id, createdDate, updatedDate, orgName, address, contactEmail,
                    deptName, deptCode);

            this.supplierName = supplierName;
            this.supplierTIN = supplierTIN;
            this.contact = contact;
        }

        public String getSupplierName() { return supplierName; }
        public String getSupplierTIN() { return supplierTIN; }
        public String getContact() { return contact; }

}
