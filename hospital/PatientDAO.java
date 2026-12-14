
package hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PatientDAO {

    // 1. Add Patient
    public void addPatient(Patient p) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO Patient(name, age, gender, phone, address) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getGender());
            ps.setString(4, p.getPhone());
            ps.setString(5, p.getAddress());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Patient Added Successfully!");
            }

            ps.close();
            con.close();

        }
        catch (Exception e) {
            System.out.println(e);
        }

    }  // addPatient ends here


    // 2. Display Patients
    public void displayPatients() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM Patient";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== PATIENT DETAILS =====");

            while (rs.next()) {

                System.out.println("Patient ID: " + rs.getInt("patient_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Address: " + rs.getString("address"));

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
    public void searchPatient(int id) {

    	try {

    	    Connection con = DBConnection.getConnection();

    	    String sql = "SELECT * FROM Patient WHERE patient_id=?";

    	    PreparedStatement ps = con.prepareStatement(sql);

    	    ps.setInt(1, id);

    	    ResultSet rs = ps.executeQuery();

    	    if (rs.next()) {

    	        System.out.println("\n===== PATIENT FOUND =====");

    	        System.out.println("Patient ID: " + rs.getInt("patient_id"));
    	        System.out.println("Name: " + rs.getString("name"));
    	        System.out.println("Age: " + rs.getInt("age"));
    	        System.out.println("Gender: " + rs.getString("gender"));
    	        System.out.println("Phone: " + rs.getString("phone"));
    	        System.out.println("Address: " + rs.getString("address"));

    	    }
    	    else {

    	        System.out.println("Patient Not Found!");

    	    }

    	    rs.close();
    	    ps.close();
    	    con.close();

    	}
    	catch (Exception e) {

    	    System.out.println(e);

    	}
    	}


 // 3. Update Patient

 public void updatePatient(int id, Patient p) {

     try {

         Connection con = DBConnection.getConnection();

         String sql = "UPDATE Patient SET name=?, age=?, gender=?, phone=?, address=? WHERE patient_id=?";

         PreparedStatement ps = con.prepareStatement(sql);

         ps.setString(1, p.getName());
         ps.setInt(2, p.getAge());
         ps.setString(3, p.getGender());
         ps.setString(4, p.getPhone());
         ps.setString(5, p.getAddress());
         ps.setInt(6, id);

         int result = ps.executeUpdate();

         if (result > 0) {
             System.out.println("Patient Updated Successfully!");
         }
         else {
             System.out.println("Patient Not Found!");
         }

         ps.close();
         con.close();

     }
     catch (Exception e) {
         System.out.println(e);
     }
 }



// 
//4. Delete Patient

public void deletePatient(int id) {

  try {

      Connection con = DBConnection.getConnection();

      String sql = "DELETE FROM Patient WHERE patient_id=?";

      PreparedStatement ps = con.prepareStatement(sql);

      ps.setInt(1, id);

      int result = ps.executeUpdate();

      if (result > 0) {
          System.out.println("Patient Deleted Successfully!");
      }
      else {
          System.out.println("Patient Not Found!");
      }

      ps.close();
      con.close();

  }
  catch (Exception e) {
      System.out.println(e);
  }
}




} 
