package airlinemanagementsystem;
import java.sql.*;
public class Conn {
    Connection c;
    Statement s;
    //CONSRUCTOR
    public Conn(){
        try {
            //ResisgterDriver
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql:///airlinemanagementsystem","root","joshua232003");
            s = c.createStatement();
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
    }
   
}
 