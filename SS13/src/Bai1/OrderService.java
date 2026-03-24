package Bai1;

import java.sql.Connection;

public class OrderService {

    public void placeOrder(int userId, int productId) {
        Connection conn = null;

        try {
            conn = DatabaseConnectionManager.getConnection();

            conn.setAutoCommit(false);

            ProductDAO productDAO = new ProductDAO();
            OrderDAO orderDAO = new OrderDAO();

            // 1. Check tồn kho
            int quantity = productDAO.getQuantity(conn, productId);

            if (quantity <= 0) {
                throw new Exception("Hết hàng");
            }

            // 2. Trừ kho
            productDAO.updateQuantity(conn, productId);

            // 3. Tạo order
            int orderId = orderDAO.createOrder(conn, userId);

            // 4. Tạo order detail
            orderDAO.insertOrderDetail(conn, orderId, productId);
            conn.commit();

            System.out.println("Đặt hàng thành công!");

        } catch (Exception e) {
            try {
                if (conn != null) conn.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            System.out.println("Đặt hàng thất bại: " + e.getMessage());

        } finally {
            try {
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}