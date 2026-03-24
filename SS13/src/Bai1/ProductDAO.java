package Bai1;

import java.sql.*;

public class ProductDAO {

    public int getQuantity(Connection conn, int productId) throws Exception {
        String sql = "SELECT quantity FROM Products WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, productId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getInt("quantity");
        }
        return 0;
    }

    public void updateQuantity(Connection conn, int productId) throws Exception {
        String sql = "UPDATE Products SET quantity = quantity - 1 WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, productId);
        ps.executeUpdate();
    }
}