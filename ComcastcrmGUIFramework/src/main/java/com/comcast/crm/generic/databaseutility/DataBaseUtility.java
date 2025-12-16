package com.comcast.crm.generic.databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

//Method to connect to database
public class DataBaseUtility {
	Connection con;
	public void getDbConnection(String url, String username, String password) throws Exception{
		
		try {
			Driver driver=new Driver();
			DriverManager.registerDriver(driver);
			con=DriverManager.getConnection(url,username,password);
		}catch (Exception e) {
			
		}
	}
	public void getDbConnection() throws Exception{
		
		try {
			Driver driver=new Driver();
			DriverManager.registerDriver(driver);
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/muthu", "root", "root");
		}catch (Exception e) {
			
		}
	}
	
	//Method to close the database connection
	public void closeDbconnection()throws SQLException{
		try {
		con.close();
	
		}catch(Exception e) {
		}
	}	
	//Method to Execute select query
	public ResultSet executeConSelectQuery(String query) throws Exception {
	ResultSet res=null;
	try {
	Statement stat=con.createStatement();
	res = stat.executeQuery(query);
	}catch(Exception e) {
	}
	return res;
	}
	
	//Method to execute non-select query
	public int executeNonselectQuery(String query) {
		int result=0;
		try {
			Statement stat=con.createStatement();
			result = stat.executeUpdate(query);
		}catch(Exception e){}
		return result;
		
	}
}
