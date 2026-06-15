package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


public class Insert {

	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/products";
		String user = "root";
		String password = "root";
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection(url, user,password);						
			System.out.println("connected successfully");
			
			PreparedStatement ps = con.prepareStatement("insert into foodProducts (foodname, price) values (? , ?)");
			
			ps.setString(1, "Biryani");
			ps.setDouble(2, 150.00);
			ps.executeUpdate();
			
			ps.setString(1, "Samosa");
			ps.setDouble(2, 20.00);
			ps.executeUpdate();
		
			ps.close();
			con.close();
			
		}catch(Exception e) {
			System.out.println(e);
		}

	}

}
