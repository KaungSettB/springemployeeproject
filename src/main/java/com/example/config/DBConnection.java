package com.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println(	myConnection()+"Connection Successful");
	}

	public static Connection myConnection() throws SQLException, ClassNotFoundException {

		Class.forName("com.mysql.cj.jdbc.Driver");

		String url = "jdbc:mysql://localhost:3306/employee";
		String username = "root";
		String password = "2210";

		Connection cn = DriverManager.getConnection(url, username, password);

		return cn;
	}
}
