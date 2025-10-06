/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author huzaif
 */
public class Users {
    private int id;
    private String name;
    private String email;
    private String password;
    
    Users(){}
    public Users(String name,String email,String password){
        this.name = name;
        this.email = email;
        this.password = password;
    }
    
    private void setId(int id){
        this.id = id;
    }
    private int getId(){
        return id;
    }
    private void setName(String name){
        this.name = name;
    }
    private String getName(){
        return name;
    }
    private void setEmail(String email){
        this.email = email;
    }
    private String getEmail(){
        return email;
    }
    private void setPassword(String password){
        this.password = password;
    }
    private String getPassword(){
        return password;
    }
}
