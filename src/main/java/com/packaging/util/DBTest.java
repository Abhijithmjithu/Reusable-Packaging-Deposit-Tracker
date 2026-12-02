package com.packaging.util;

import java.sql.Connection;

public class DBTest {

	public static void main(String[] args) {
		Connection con = DBConnection.getConnection();
		if (con != null) {
			System.out.println("Connection Established Successfully");
		} else {
			System.out.println("DB Connection Failed");
		}
	}
}
