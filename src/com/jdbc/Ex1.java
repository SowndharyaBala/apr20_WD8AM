package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class Ex1 {

	public static void main(String[] args) {
		
		//Jdbc Driver -> interface , java.sql  => communicate with database
		//com.mysql.cj.jdbc.Driver => class  , mysqlconnector jar 
		//connection => interface , java.sql => repr the conn b/w java and database
		//DriverManager => class, => manage the jdbc drivers and create database connection
		//getConnection() => static method  => establish connection
		//Class.forName() => static method =>load the jdbc driver into memory
		//Statement => interface => execute static sql queries
		//PreparedStatement => interface => execute dynamic sql queries(parameters)
		//ResultSet =>interface => Stores and process the data returned by the select query
		//executeUpdate() => method =>execute insert, update, delete and return affected row count
		//executeQuery()  => method => execute select queries and return the resultSet
		
		String url = "jdbc:mysql://localhost:3306/products";
		String user = "root";
		String password = "root";
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection(url, user,password);
			con.close();
			
			System.out.println("connected succefully");
		}catch(Exception e) {
			System.out.println(e);
		}

	}

}
