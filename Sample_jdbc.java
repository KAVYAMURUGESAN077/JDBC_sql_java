import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Sample_jdbc {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/sample";
    private static final String USER = "root";
    private static final String PASS = "root";
    public static void main(String[] args){
        String insertSql = "INSERT INTO Employees(name,salary ) VALUES(?,?)";
        String selectSql = "SELECT id, name, salary FROM Employees";

        try(Connection conn = DriverManager.getConnection(DB_URL,USER,PASS);
        PreparedStatement insertStmt = conn.prepareStatement(insertSql)){
            System.out.println("----------Executing INSERT operation-----");
            insertStmt.setString(1,"John Doe");
            insertStmt.setDouble(2, 50000.00);
            int rowsAffected = insertStmt.executeUpdate();
            System.out.println(rowsAffected + "row(s) inserted Successfully.");

            insertStmt.setString(1, "Jane Smith");
            insertStmt.setDouble(2, 65000.00);
            rowsAffected = insertStmt.executeUpdate();
            System.out.println(rowsAffected + "rows(s) inserted Successfully.");
            System.out.println("\n--Executing SELECT operation--- ");
            try(
                PreparedStatement SelectStmt = conn.prepareStatement( selectSql);
                ResultSet rs = SelectStmt.executeQuery()){
                    System.out.println("Employee Data:");
                    System.out.println("-----------");
                    while(rs.next()){
                        int id = rs.getInt("id");
                        String name = rs.getString("name");
                        double salary = rs.getDouble("salary");
                        System.out.printf("ID: %d,Name: %s, salary: $%.2f%n", id,name,salary);
                    }
            }
        }
          catch(SQLException e){
            System.err.println("SQl Exception occured:"+e.getMessage());
            e.printStackTrace();
          }

    }
    
}
