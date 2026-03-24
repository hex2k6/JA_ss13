package Bai3;

import java.sql.Connection;

class ThanhToanService {

    private PatientWalletDAO walletDAO = new PatientWalletDAO();
    private InvoiceDAO invoiceDAO = new InvoiceDAO();

    public void xuatVienVaThanhToan(int maBenhNhan, double tienVienPhi) {
        Connection conn = null;

        try {
            conn = DatabaseConnectionManager.getConnection();
            conn.setAutoCommit(false);

            double soDu = walletDAO.getBalance(conn, maBenhNhan);

            if (soDu < tienVienPhi) {
                throw new Exception("Số dư không đủ!");
            }

            int row1 = walletDAO.deductMoney(conn, maBenhNhan, tienVienPhi);
            if (row1 == 0) {
                throw new Exception("Trừ tiền thất bại!");
            }

            int row2 = invoiceDAO.updateBed(conn, maBenhNhan);
            if (row2 == 0) {
                throw new Exception("Giải phóng giường thất bại!");
            }

            int row3 = invoiceDAO.updatePatientStatus(conn, maBenhNhan);
            if (row3 == 0) {
                throw new Exception("Cập nhật trạng thái thất bại!");
            }

            conn.commit();
            System.out.println("Thành công!");

        } catch (Exception e) {
            try {
                if (conn != null) conn.rollback();
                System.out.println("Rollback: " + e.getMessage());
            } catch (Exception ex) {
                ex.printStackTrace();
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
