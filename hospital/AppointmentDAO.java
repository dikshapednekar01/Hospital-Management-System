
package hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AppointmentDAO {

    // 1. Book Appointment
    public void bookAppointment(Appointment a) {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) return;

            String sql = "INSERT INTO Appointment "
                    + "(patient_id, doctor_id, appointment_date, appointment_time, status) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, a.getPatientId());
            ps.setInt(2, a.getDoctorId());
            ps.setDate(3, java.sql.Date.valueOf(a.getAppointmentDate()));
            ps.setTime(4, java.sql.Time.valueOf(a.getAppointmentTime()));
            ps.setString(5, a.getStatus());

            ps.executeUpdate();

            System.out.println("Appointment Booked Successfully!");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 2. Display Appointments
    public void displayAppointments() {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) return;

            String sql = "SELECT a.appointment_id, p.name AS patient_name, "
                    + "d.name AS doctor_name, a.appointment_date, "
                    + "a.appointment_time, a.status "
                    + "FROM Appointment a "
                    + "JOIN Patient p ON a.patient_id = p.patient_id "
                    + "JOIN Doctor d ON a.doctor_id = d.doctor_id";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("----------------------");
                System.out.println("Appointment ID: " + rs.getInt("appointment_id"));
                System.out.println("Patient Name: " + rs.getString("patient_name"));
                System.out.println("Doctor Name: " + rs.getString("doctor_name"));
                System.out.println("Date: " + rs.getDate("appointment_date"));
                System.out.println("Time: " + rs.getTime("appointment_time"));
                System.out.println("Status: " + rs.getString("status"));
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 3. Search Appointment
    public void searchAppointment(int id) {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) return;

            String sql = "SELECT * FROM Appointment WHERE appointment_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Appointment Found!");
                System.out.println("Appointment ID: " + rs.getInt("appointment_id"));
                System.out.println("Patient ID: " + rs.getInt("patient_id"));
                System.out.println("Doctor ID: " + rs.getInt("doctor_id"));
                System.out.println("Date: " + rs.getDate("appointment_date"));
                System.out.println("Time: " + rs.getTime("appointment_time"));
                System.out.println("Status: " + rs.getString("status"));
            } else {
                System.out.println("Appointment Not Found!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 4. Update Appointment
    public void updateAppointment(int id, Appointment a) {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) return;

            String sql = "UPDATE Appointment SET patient_id=?, doctor_id=?, "
                    + "appointment_date=?, appointment_time=?, status=? "
                    + "WHERE appointment_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, a.getPatientId());
            ps.setInt(2, a.getDoctorId());
            ps.setDate(3, java.sql.Date.valueOf(a.getAppointmentDate()));
            ps.setTime(4, java.sql.Time.valueOf(a.getAppointmentTime()));
            ps.setString(5, a.getStatus());
            ps.setInt(6, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Appointment Updated Successfully!");
            } else {
                System.out.println("Appointment Not Found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 5. Cancel Appointment
    public void cancelAppointment(int id) {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) return;

            String sql = "UPDATE Appointment SET status='Cancelled' "
                    + "WHERE appointment_id=? AND status='Booked'";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Appointment Cancelled Successfully!");
            } else {
                System.out.println("Appointment Not Found or Already Cancelled!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
