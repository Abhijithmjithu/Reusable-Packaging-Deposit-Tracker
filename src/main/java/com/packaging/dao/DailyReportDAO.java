
package com.packaging.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

import com.packaging.util.DBConnection;

public class DailyReportDAO {

	public Map<String, Object> getDailyReport() {

		Map<String, Object> report = new HashMap<>();

		report.put("totalTransactions", 0);
		report.put("totalIssued", 0);
		report.put("totalDeposit", 0.0);
		report.put("totalReturnTransactions", 0);
		report.put("totalReturned", 0);
		report.put("totalRefund", 0.0);

		String issueSql = "SELECT " + "COUNT(*) AS total_transactions, "
				+ "COALESCE(SUM(quantity_issued), 0) AS total_issued, "
				+ "COALESCE(SUM(deposit_collected), 0) AS total_deposit " + "FROM container_transactions "
				+ "WHERE DATE(issue_date) = CURDATE()";

		String returnSql = "SELECT " + "COUNT(*) AS total_return_transactions, "
				+ "COALESCE(SUM(quantity_returned), 0) AS total_returned, "
				+ "COALESCE(SUM(refund_amount), 0) AS total_refund " + "FROM container_returns "
				+ "WHERE DATE(return_date) = CURDATE()";

		try (Connection con = DBConnection.getConnection()) {

			try (PreparedStatement ps = con.prepareStatement(issueSql); ResultSet rs = ps.executeQuery()) {

				if (rs.next()) {
					report.put("totalTransactions", rs.getInt("total_transactions"));

					report.put("totalIssued", rs.getInt("total_issued"));

					report.put("totalDeposit", rs.getDouble("total_deposit"));
				}
			}

			try (PreparedStatement ps = con.prepareStatement(returnSql); ResultSet rs = ps.executeQuery()) {

				if (rs.next()) {
					report.put("totalReturnTransactions", rs.getInt("total_return_transactions"));

					report.put("totalReturned", rs.getInt("total_returned"));

					report.put("totalRefund", rs.getDouble("total_refund"));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return report;
	}
}
