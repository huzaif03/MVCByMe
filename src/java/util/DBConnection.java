/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.sql.*;
/**
 *
 * @author huzaif
 */
public class DBConnection {
    private static final String url="jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=UTC";
    private static final String user="root";
    private static final String pass="root";
    
    public static Connection getConnection()throws SQLException {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded!");
        }catch(ClassNotFoundException cnf){
            cnf.printStackTrace();
        }    
        return DriverManager.getConnection(url, user, pass);
    }
}
