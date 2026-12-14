
package hospital;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            String url = "jdbc:mysql://localhost:3306/hospital?useSSL=false&allowPublicKeyRetrieval=true";

            String username = "root";
            String password = "#####";

            con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

        }
        catch (Exception e) {

            System.out.println("Connection Failed!");
            System.out.println(e);

        }

        return con;
    }
}
