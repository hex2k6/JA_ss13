package Bai1;

import java.sql.*;

public class OrderDAO {

    public int createOrder(Connection conn, int userId) throws Exception {
        String sql = "INSERT INTO Orders(user_id) VALUES(?)";
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setInt(1, userId);
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            return rs.getInt(1);
        }
        return -1;
    }

    public void insertOrderDetail(Connection conn, int orderId, int productId) throws Exception {
        String sql = "INSERT INTO Order_Details(order_id, product_id) VALUES(?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, orderId);
        ps.setInt(2, productId);
        ps.executeUpdate();
    }
}