/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itproject;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author kavin
 */
public class connection {

    Connection conn=null;
    
    public static Connection connectdb(){
        
        
        try{
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url="jdbc:mysql://localhost:3306/regis";
            String username="root";
            String password="200078101158";
            Connection conn=java.sql.DriverManager.getConnection(url,username,password);
            return conn;
        
            
        }
        catch(Exception e){
            System.out.println(e);
        }
         
        return null;
         }
    
 
}
