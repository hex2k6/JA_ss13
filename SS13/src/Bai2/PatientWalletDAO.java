package Bai2;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PatientWalletDAO {

    public void deductMoney(Connection conn, int patientId, double amount) throws Exception {
        String sql = "UPDATE Patient_Wallet SET balance = balance - ? WHERE patient_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDouble(1, amount);
        ps.setInt(2, patientId);
        ps.executeUpdate();
    }
}