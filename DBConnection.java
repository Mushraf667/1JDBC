import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {
    public static void main(String[] args) {
    String url ="jdbc:mysql://localhost:3306/employee_management";
    String username = "root";
    String password = "root";
    
    try{
        Connection con=DriverManager.getConnection(url,username,password);
        System.out.println("Connected");
    }
    catch(Exception e){
        System.out.println("Failed to connect");
    }
}
}