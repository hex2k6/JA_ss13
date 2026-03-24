package Bai3;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

class PatientWalletDAO {

    public double getBalance(Connection conn, int maBenhNhan) throws Exception {
        String sql = "SELECT so_du FROM benh_nhan WHERE ma_benh_nhan = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, maBenhNhan);

        ResultSet rs = ps.executeQuery();

        if (!rs.next()) {
            throw new Exception("Không tìm thấy bệnh nhân!");
        }

        return rs.getDouble("so_du");
    }

    public int deductMoney(Connection conn, int maBenhNhan, double tienVienPhi) throws SQLException {
        String sql = "UPDATE benh_nhan SET so_du = so_du - ? WHERE ma_benh_nhan = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDouble(1, tienVienPhi);
        ps.setInt(2, maBenhNhan);

        return ps.executeUpdate();
    }
}
