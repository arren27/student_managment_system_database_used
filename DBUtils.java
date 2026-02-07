import java.sql.*;
public class DBUtils {
    static Connection con;
    static Statement stmt;
static {
    try{
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/student_managment";
        String user ="root";
        String password = "arnav@anu";


        con = DriverManager.getConnection(url, user, password);
        stmt = con.createStatement();
    } catch (SQLException e){
        System.out.println("DB connection error:"+ e.getMessage());
    } catch (ClassNotFoundException e){
        System.out.println("Driver not found:"+ e.getMessage());
    }
}
    public static void executeQuery(String query) {
        try{
            stmt.execute(query);
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static ResultSet executeQueryGetResult(String query) {
        try{
            return stmt.executeQuery(query);
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
