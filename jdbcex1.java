package com.artoftesting.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcex1 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Class.forName("oracle.jdbc.driver.OracleDriver");

		Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/orcl", "system", "admin123");
		Statement st = conn.createStatement();
		System.out.println(st.execute(
				"insert into Persons(PersonID,LastName,FirstName,Address,City) values(7,'Ya','Abhi','Dahr','De')"));
		System.out.println("Query executed");
		conn.close();

	}

}
