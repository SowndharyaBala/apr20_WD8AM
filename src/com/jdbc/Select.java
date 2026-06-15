package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Select {

	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/products";
		String user = "root";
		String password = "root";
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection(url, user,password);						
			System.out.println("connected successfully");
			
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("Select * from foodProducts");
			
			while(rs.next()) {
				System.out.println(rs.getInt("id") + " " + rs.getString("foodname") + " " +  rs.getDouble("price"));
			}
			
			rs.close();
			st.close();
			con.close();
			
		}catch(Exception e) {
			System.out.println(e);
		}

	}

}
