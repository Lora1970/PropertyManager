import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcPropertySelect {
    public static void main(String[] args) {
        try (
                Connection conn = DriverManager.getConnection(
                        "jdbc:sqlserver://WINDOWS11\\SQLEXPRESS:61711;"
                        + "DatabaseName=Realestate;encrypt=true;"
                        + "trustServerCertificate=true;user=JavaUser;password=Javapass123");

                Statement stmt = conn.createStatement();
        ) {
            String strSelect = "select address, type, price, area from properties";
            System.out.println("The SQL statement is: " + strSelect + "\n");

            ResultSet rset = stmt.executeQuery(strSelect);

            System.out.println("The records selected are:");
            int rowCount = 0;
            while (rset.next()) {
                String address = rset.getString("address");
                String type = rset.getString("type");
                double price = rset.getDouble("price");
                int area = rset.getInt("area");
                System.out.println(address + ", " + type + ", " + price + ", " + area);
                rowCount++;
            }
            System.out.println("Total number of records = " + rowCount);

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}

