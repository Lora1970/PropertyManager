import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcPropertyUpdate {
    public static void main(String[] args) {
        try (
                Connection conn = DriverManager.getConnection(
                        "jdbc:sqlserver://WINDOWS11\\SQLEXPRESS:61711;"
                        + "DatabaseName=Realestate;encrypt=true;"
                        + "trustServerCertificate=true;user=JavaUser;password=Javapass123");

                Statement stmt = conn.createStatement();
        ) {
            // Увеличаване на цената със 7% и площта с 1 кв.м за id=1001
            String strUpdate = "update properties set price = price*1.07,"
                               + " area = area+1 where id = 1001";
            System.out.println("The SQL statement is: " + strUpdate + "\n");
            int countUpdated = stmt.executeUpdate(strUpdate);
            System.out.println(countUpdated + " records affected.\n");

            // SELECT за проверка на UPDATE
            String strSelect = "select * from properties where id = 1001";
            System.out.println("The SQL statement is: " + strSelect + "\n");
            ResultSet rset = stmt.executeQuery(strSelect);
            while (rset.next()) {
                System.out.println(rset.getInt("id") + ", "
                                   + rset.getString("address") + ", "
                                   + rset.getString("type") + ", "
                                   + rset.getDouble("price") + ", "
                                   + rset.getInt("area"));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
