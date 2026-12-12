package com.pro.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

public class DBConnection {
	
	private static final String DB_URL= "jdbc:mysql://localhost:3306/orangehrm";
	private static final String DB_USRNAME="root";
	private static final String PASSWORD="";
	
	public static Connection getDbConnection()
	{
		try {
			Connection conn=DriverManager.getConnection(DB_URL,DB_USRNAME,PASSWORD);
			System.out.println("DB connection Successfull");
			return conn;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			
			System.out.println("Error while establishing connection");
			e.printStackTrace();
			return null;
		}	
	}
	
	
	public static Map<String, String> getEmployeeDetails(String employee_id) throws SQLException {

	    String query = "SELECT emp_firstname, emp_middle_name, emp_lastname FROM hs_hr_employee";

	    Map<String, String> employeeDetails = new HashMap<>();

	    try (Connection conn = getDbConnection();
	         Statement stmt = conn.createStatement();
	         ResultSet rs = stmt.executeQuery(query)) {

	        System.out.println("Executing query: " + query);

	        if (rs.next()) {
	            String firstName = rs.getString("emp_firstname");
	            String middleName = rs.getString("emp_middle_name");
	            String lastName = rs.getString("emp_lastname");
	            
	            
	            employeeDetails.put("firstName", firstName);
	            employeeDetails.put("middleName", middleName!=null ?middleName:" ");
	            employeeDetails.put("lastName", lastName);
	            System.out.println("Query executed successfully");
	            System.out.println("Employee data fetched");
	        }
	        else {
	        	System.out.println("Emplyee data fetched");}
	    }
		
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("Error while executing query");
		}
	    
	    return employeeDetails;
	}
}
