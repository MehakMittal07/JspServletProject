package org.studyeasy.config;
import java.sql.Connection;
//this class can be used to initialize the datbase conection 
import java.sql.DriverManager;
import java.sql.SQLException;
public class DatabaseConfig {
	public static Connection getConnection(){
		//initialize all the information regarding
		//Database Connection
		String dbURL="jdbc:mysql://localhost:3306/studyeasy?useSSL=false";
		//Database name to access
		String dbUsername="root";
		String dbPassword="Gulla1908";
		Connection con=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    con=DriverManager.getConnection(dbURL,dbUsername,dbPassword);
			
		} catch(ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return con;
	}
}
