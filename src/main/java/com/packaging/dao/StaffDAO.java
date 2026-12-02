package com.packaging.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.mysql.cj.protocol.Resultset;
import com.packaging.model.Staff;
import com.packaging.util.DBConnection;

public class StaffDAO {

	public Staff login(String email, String password) {
		Staff staff = null;

		String sql = "select * from staff where email = ? and password = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql);) {
			ps.setString(1, email);
			ps.setString(2, password);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				staff = new Staff();
				staff.setStaffId(rs.getInt("staff_id"));
				staff.setEmail(rs.getString("email"));
				staff.setPassword(rs.getString("password"));
				staff.setStaffName(rs.getString("staff_name"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return staff;
	}
}
