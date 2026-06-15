package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Delete {

	public static void main(String[] args) {
				
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/products", "root", "root");						
			System.out.println("connected successfully");
			
	
			PreparedStatement ps = con.prepareStatement("delete from foodProducts where id = ? ");
			
			ps.setInt(1, 3);
			ps.executeUpdate();
		
		
			ps.close();
			con.close();
			
		}catch(Exception e) {
			System.out.println(e);
		}
	}

}
