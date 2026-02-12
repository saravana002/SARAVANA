import java.sql.*;
public class student {
    public static void main(String args[]) throws SQLException {
        //class.forName("com.mysql.ci.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/Project";
        String user_name = "root";
        String password = "Anavaras@2006";
        Connection con = DriverManager.getConnection(url, user_name, password);
        System.out.println("MY SQL IS CONNECCTED SUCCESSFULLY");
    }
}
