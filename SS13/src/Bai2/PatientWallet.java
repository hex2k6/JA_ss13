package Bai2;

public class PatientWallet {
    private int patientId;
    private double balance;

    public PatientWallet(int patientId, double balance) {
        this.patientId = patientId;
        this.balance = balance;
    }

    public int getPatientId() {
        return patientId;
    }

    public double getBalance() {
        return balance;
    }
}