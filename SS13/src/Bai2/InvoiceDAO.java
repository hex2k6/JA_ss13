package Bai2;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class InvoiceDAO {

    public void updateStatus(Connection conn, int invoiceId) throws Exception {
        String sql = "UPDATE Invoices SET status = 'PAID' WHERE invoice_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, invoiceId);
        ps.executeUpdate();
    }
}