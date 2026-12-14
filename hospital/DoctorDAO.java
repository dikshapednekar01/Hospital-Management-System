
package hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DoctorDAO {

public void addDoctor(Doctor d) {

    try {

        Connection con = DBConnection.getConnection();

        if (con == null) {
            return;
        }

        String sql = "INSERT INTO Doctor(name, specialization, phone, consultation_fee) VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, d.getName());
        ps.setString(2, d.getSpecialization());
        ps.setString(3, d.getPhone());
        ps.setDouble(4, d.getConsultationFee());

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Doctor Added Successfully!");
        }
        
        

        ps.close();
        con.close();

    }
    catch (Exception e) {
        System.out.println(e);
    }
}


public void displayDoctors() {

    try {

        Connection con = DBConnection.getConnection();

        if (con == null) return;

        String sql = "SELECT * FROM Doctor";

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n===== DOCTOR DETAILS =====");

        while (rs.next()) {

            System.out.println("Doctor ID: " + rs.getInt("doctor_id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Specialization: " + rs.getString("specialization"));
            System.out.println("Phone: " + rs.getString("phone"));
            System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));

            System.out.println("----------------------------");
        }

        rs.close();
        ps.close();
        con.close();

    }
    catch (Exception e) {
        System.out.println(e);
    }
}

public void searchDoctor(String specialization) {

    try {

        Connection con = DBConnection.getConnection();

        if (con == null) return;

        String sql = "SELECT * FROM Doctor WHERE specialization LIKE ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, "%" + specialization + "%");

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("\n===== DOCTOR FOUND =====");

            System.out.println("Doctor ID: " + rs.getInt("doctor_id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Specialization: " + rs.getString("specialization"));
            System.out.println("Phone: " + rs.getString("phone"));
            System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
        }

        if (!found) {
            System.out.println("Doctor Not Found!");
        }

        rs.close();
        ps.close();
        con.close();

    }
    catch (Exception e) {
        System.out.println(e);
    }
}

public void updateDoctor(int id, Doctor d) {

    try {

        Connection con = DBConnection.getConnection();

        if (con == null) return;

        String sql = "UPDATE Doctor SET name=?, specialization=?, phone=?, consultation_fee=? WHERE doctor_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, d.getName());
        ps.setString(2, d.getSpecialization());
        ps.setString(3, d.getPhone());
        ps.setDouble(4, d.getConsultationFee());
        ps.setInt(5, id);

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Doctor Updated Successfully!");
        }
        else {
            System.out.println("Doctor Not Found!");
        }

        ps.close();
        con.close();

    }
    catch (Exception e) {
        System.out.println(e);
    }
}

public void deleteDoctor(int id) {

    try {

        Connection con = DBConnection.getConnection();

        if (con == null) return;

        String sql = "DELETE FROM Doctor WHERE doctor_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Doctor Deleted Successfully!");
        }
        else {
            System.out.println("Doctor Not Found!");
        }

        ps.close();
        con.close();

    }
    catch (Exception e) {
        System.out.println(e);
    }
}


}
