package mypackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Example1 {
    public static void main(String args[]){
        try{
            String url="jdbc:mysql://localhost:3306/";
            String userName ="root";
            String password ="ashu@24";

            Connection conn = DriverManager.getConnection(url,userName,password);
            Statement stm = conn.createStatement();

            String query = "create database mydatabase";
            stm.execute(query);
            System.out.println("Database created successfully");
            conn.close();
    }catch(Exception e) {
            e.printStackTrace();
        }

        }
}
