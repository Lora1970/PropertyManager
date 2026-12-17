import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcPropertyInsert {
    public static void main(String[] args) {
        try (
                Connection conn = DriverManager.getConnection(
                        "jdbc:sqlserver://WINDOWS11\\SQLEXPRESS:61711;"
                        + "DatabaseName=Realestate;encrypt=true;"
                        + "trustServerCertificate=true;user=JavaUser;password=Javapass123");

                Statement stmt = conn.createStatement();
        ) {
            String sqlDelete = "delete from properties where id >= 3000 and id < 4000";
            System.out.println("The SQL statement is: " + sqlDelete + "\n");
            int countDeleted = stmt.executeUpdate(sqlDelete);
            System.out.println(countDeleted + " records deleted.\n");

            String sqlInsert = "insert into properties values (3001, N'София, ул. Граф Игнатиев 3', "
                               + "N'апартамент', 120000, 65)";
            System.out.println("The SQL statement is: " + sqlInsert + "\n");
            int countInserted = stmt.executeUpdate(sqlInsert);
            System.out.println(countInserted + " records inserted.\n");

            sqlInsert = "insert into properties values "
                        + "(3002, N'Пловдив, ул. Княз Александър 7', N'къща', 210000, 140),"
                        + "(3003, N'Бургас, кв. Морски', N'парцел', 45000, 420)";
            System.out.println("The SQL statement is: " + sqlInsert + "\n");
            countInserted = stmt.executeUpdate(sqlInsert);
            System.out.println(countInserted + " records inserted.\n");

            sqlInsert = "insert into properties (id, address, type) "
                        + "values (3004, N'Русе, ул. Александровска 12', N'апартамент')";
            System.out.println("The SQL statement is: " + sqlInsert + "\n");
            countInserted = stmt.executeUpdate(sqlInsert);
            System.out.println(countInserted + " records inserted.\n");

            String strSelect = "select * from properties";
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

