/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.*;
import util.DBConnection;
/**
 *
 * @author huzaif
 */
public class UsersDAO {
    public Boolean registerUser(Users users) throws SQLException{
        String sql = "INSERT INTO users(name,email,password) VALUES(?,?,?)";
        Boolean result=false;
            Connection con = DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1, "name");
            ps.setString(2,"email");
            ps.setString(3, "password");
            result = ps.executeUpdate() > 0;
            return result;
    }
}
