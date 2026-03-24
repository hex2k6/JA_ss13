package Bai3;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

class InvoiceDAO {

    public int updateBed(Connection conn, int maBenhNhan) throws SQLException {
        String sql = "UPDATE giuong SET trang_thai = 'TRONG' WHERE ma_benh_nhan = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, maBenhNhan);

        return ps.executeUpdate();
    }

    public int updatePatientStatus(Connection conn, int maBenhNhan) throws SQLException {
        String sql = "UPDATE benh_nhan SET trang_thai = 'DA_XUAT_VIEN' WHERE ma_benh_nhan = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, maBenhNhan);

        return ps.executeUpdate();
    }
}
