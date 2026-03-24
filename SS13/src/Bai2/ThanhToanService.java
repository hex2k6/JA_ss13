package Bai2;

import java.sql.Connection;

public class ThanhToanService {

    public void thanhToan(int patientId, int invoiceId, double amount) {
        Connection conn = null;

        try {
            conn = DatabaseConnectionManager.getConnection();

            conn.setAutoCommit(false);

            PatientWalletDAO walletDAO = new PatientWalletDAO();
            InvoiceDAO invoiceDAO = new InvoiceDAO();

            // 1. Trừ tiền ví
            walletDAO.deductMoney(conn, patientId, amount);

            // 2. Update hóa đơn
            invoiceDAO.updateStatus(conn, invoiceId);

            conn.commit();

            System.out.println("Thanh toán thành công!");

        } catch (Exception e) {

            System.out.println("Lỗi: " + e.getMessage());

            try {
                if (conn != null) {
                    conn.rollback();
                    System.out.println("Đã rollback!");
                }
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }

        } finally {
            try {
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}