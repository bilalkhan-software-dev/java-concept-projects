package JavaWithJDBC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class DemoAndSyntax {
    public static void main(String[] args) {
        // Driver load
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }


        // connection established
        try {
            String url =  "jdbc:mysql://localhost:3306/" ;
            String username  = "root" ;
            String pass = "SJ8W@vWN" ;
            Connection con = DriverManager.getConnection(url,username,pass);
            // statement

            Statement stm = con.createStatement();
            BufferedReader takingInput = new BufferedReader(new InputStreamReader(System.in));
            String dataBaseName = takingInput.readLine();
            System.out.println("Connection created Successfully");
            // Execute Query
            String query =  "create database "+ dataBaseName ;
            stm.execute(query);
            System.out.println("DataBase " + dataBaseName  + " Created Successfully");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }



        // Driver load
        // connection established
        // statement
        // execution
        // connection close
    }
}
