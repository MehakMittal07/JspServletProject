package org.studyeasy.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.studyeasy.config.DatabaseConfig;
import org.studyeasy.entity.User;




//... imports

public class UsersModel {
 public List<User> listuser() throws RuntimeException { // Throws a RuntimeException
     List<User> listusers = new ArrayList<User>();
     Connection connect = DatabaseConfig.getConnection();
     Statement stmt = null;
     ResultSet rs = null;

     // FIX: Use the fully qualified table name as seen in your successful query
     String query = "Select * from studyeasy.users"; 
     
     try {
         if (connect == null) {
             // If connection is null, throw an exception immediately for debugging
             throw new SQLException("Database connection failed (connect is null).");
         }

         stmt = connect.createStatement();
         rs = stmt.executeQuery(query);
         
         while (rs.next()) {
             listusers.add(new User(rs.getInt("user_id"), rs.getString("username"), rs.getString("email")));
         }
     } catch (SQLException e) {
         // Re-throw the exception as a runtime exception so it is visible
         throw new RuntimeException("SQL Error in UsersModel: " + e.getMessage(), e);
     }

     return listusers;
 
 }

 public void addUser(User newUser) {
	 Connection connect=null;
	 PreparedStatement statement=null;
	 try {
		 connect=DatabaseConfig.getConnection();
		 String username =newUser.getUsername();
		 String email=newUser.getEmail();
		 String query="insert into studyeasy.users (username,email) values (?,?)";
		 statement=connect.prepareStatement(query);
		 statement.setString(1,username);
		 statement.setString(2,email);
		 statement.execute();
	 }
	 catch (SQLException e) {
		 e.printStackTrace();
	 }
	 
 }
 public void updateUser( User updatedUser) {
	 Connection connect=null;
	 PreparedStatement statement=null;
	 try {
		 connect=DatabaseConfig.getConnection();
		 int userId=updatedUser.getUser_id();
		 String username =updatedUser.getUsername();
		 String email=updatedUser.getEmail();
		 String query="update studyeasy.users set username=?,email=? where user_Id=?";
		 statement=connect.prepareStatement(query);
		 statement.setString(1,username);
		 statement.setString(2,email);
		 statement.setInt(3, userId);
		 statement.execute();
		 
 }
	 catch (SQLException e) {
		 e.printStackTrace();
	 }
 }
 public void deleteUser( int userID) {
	 Connection connect=null;
	 PreparedStatement statement=null;
	 try {
		 connect=DatabaseConfig.getConnection();
		 String query="delete from studyeasy.users where user_Id=?";
		 statement=connect.prepareStatement(query);
		 statement.setInt(1, userID);
		 statement.execute();
 }
	 catch (SQLException e) {
		 e.printStackTrace();
	 }
 }
}