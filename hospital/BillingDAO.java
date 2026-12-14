
package hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BillingDAO {

    // 1. Generate Bill
    public void generateBill(int appointmentId, double medicineCharges) {

        String feeSql = "SELECT d.consultation_fee " +
                        "FROM Appointment a " +
                        "JOIN Doctor d ON a.doctor_id = d.doctor_id " +
                        "WHERE a.appointment_id = ?";

        String billSql = "INSERT INTO Billing " +
                "(appointment_id, consultation_fee, medicine_charges, total_amount, bill_date) " +
                "VALUES (?, ?, ?, ?, CURRENT_DATE())";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            double consultationFee;

            try (PreparedStatement ps = con.prepareStatement(feeSql)) {

                ps.setInt(1, appointmentId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        System.out.println("Appointment ID not found!");
                        return;
                    }

                    consultationFee = rs.getDouble("consultation_fee");
                }
            }

            Billing bill = new Billing(
                    appointmentId, consultationFee, medicineCharges);

            try (PreparedStatement ps = con.prepareStatement(billSql)) {

                ps.setInt(1, bill.getAppointmentId());
                ps.setDouble(2, bill.getConsultationFee());
                ps.setDouble(3, bill.getMedicineCharges());
                ps.setDouble(4, bill.getTotalAmount());

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Bill Generated Successfully!");
                    System.out.println("Consultation Fee: " + consultationFee);
                    System.out.println("Medicine Charges: " + medicineCharges);
                    System.out.println("Total Amount: " + bill.getTotalAmount());
                }
            }

        } catch (Exception e) {
            System.out.println("Billing Error: " + e.getMessage());
        }
    }

    // 2. Display All Bills
    public void displayBills() {

        String sql = "SELECT * FROM Billing";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("------------------------");
                    System.out.println("Bill ID: " + rs.getInt("bill_id"));
                    System.out.println("Appointment ID: " + rs.getInt("appointment_id"));
                    System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
                    System.out.println("Medicine Charges: " + rs.getDouble("medicine_charges"));
                    System.out.println("Total Amount: " + rs.getDouble("total_amount"));
                    System.out.println("Bill Date: " + rs.getDate("bill_date"));
                }

                if (!found) {
                    System.out.println("No Bills Found!");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 3. Search Bill
    public void searchBill(int billId) {

        String sql = "SELECT * FROM Billing WHERE bill_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, billId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        System.out.println("Bill Found!");
                        System.out.println("Bill ID: " + rs.getInt("bill_id"));
                        System.out.println("Appointment ID: " + rs.getInt("appointment_id"));
                        System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
                        System.out.println("Medicine Charges: " + rs.getDouble("medicine_charges"));
                        System.out.println("Total Amount: " + rs.getDouble("total_amount"));
                        System.out.println("Bill Date: " + rs.getDate("bill_date"));
                    } else {
                        System.out.println("Bill Not Found!");
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
