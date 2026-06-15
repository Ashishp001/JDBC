package mypackage;

import java.sql.*;

public class Student {

        public void createTable() {
            try {
                String url = "jdbc:mysql://localhost:3306/mydatabase";
                String userName = "root";
                String password = "ashu@24";

                Connection conn = DriverManager.getConnection(url, userName, password);
                Statement stm = conn.createStatement();

                String query = "create table student (sid int(3),sname  varchar(20),semail varchar(200))";
                stm.execute(query);
                System.out.println("table created  successfully");
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        public void createData() {
            try {
                String url = "jdbc:mysql://localhost:3306/mydatabase";
                String userName = "root";
                String password = "ashu@24";

                Connection conn = DriverManager.getConnection(url, userName, password);
                Statement stm = conn.createStatement();

                String query = "INSERT into student(sid,sname,semail) VALUES(101,'Booo','booo@gmail.com')";
                 stm.execute(query);
                 System.out.println("Data is created successfully");
            } catch (Exception e) {
               e.printStackTrace();
            }
        }
        public void readData(){
            try{
                String url = "jdbc:mysql://localhost:3306/mydatabase";
                String userName = "root";
                String password = "ashu@24";

                Connection conn = DriverManager.getConnection(url,userName,password);
                String query = "Select * from student";
                Statement stm = conn.createStatement();
                ResultSet rs = stm.executeQuery(query);
                while(rs.next()){
                    System.out.println("Id ="+rs.getInt(1));
                    System.out.println("Name ="+rs.getString(2));
                    System.out.println("Email="+rs.getString(3));
                }
                System.out.println("read data successfully"+rs);
                conn.close();

            }catch(Exception e){
                e.printStackTrace();
            }
        }
        public void updateData(){
            try{
                String url = "jdbc:mysql://localhost:3306/mydatabase";
                String userName = "root";
                String password = "ashu@24";

                Connection conn = DriverManager.getConnection(url,userName,password);
                String query = "UPDATE student set sid = ? where sname = ?";

                PreparedStatement pstm = conn.prepareStatement(query);
                pstm.setInt(1,102);
                pstm.setString(2,"Booo");
                pstm.execute();
                System.out.println("data update successfully");
            }catch(Exception e){
                e.printStackTrace();
            }
        }
        public static void main(String args[]){

        }
    }

