package Bai2;

public class Invoice {
    private int invoiceId;
    private String status;

    public Invoice(int invoiceId, String status) {
        this.invoiceId = invoiceId;
        this.status = status;
    }

    public int getInvoiceId() {
        return invoiceId;
    }

    public String getStatus() {
        return status;
    }
}