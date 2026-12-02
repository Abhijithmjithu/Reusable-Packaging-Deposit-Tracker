
package com.packaging.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.packaging.model.ContainerReturn;
import com.packaging.util.DBConnection;

public class ContainerReturnsDAO {

	public int getTotalReturnedQuantity(int transactionId) {

		int totalReturned = 0;

		String sql = "SELECT SUM(quantity_returned) " + "FROM container_returns WHERE transaction_id = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, transactionId);

			try (ResultSet rs = ps.executeQuery()) {

				if (rs.next()) {
					totalReturned = rs.getInt(1);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return totalReturned;
	}

	public boolean addReturn(ContainerReturn containerReturn) {

		boolean status = false;

		String sql = "INSERT INTO container_returns " + "(transaction_id, quantity_returned, refund_amount) "
				+ "VALUES (?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, containerReturn.getTransactionId());
			ps.setInt(2, containerReturn.getQuantityReturned());
			ps.setDouble(3, containerReturn.getRefundAmount());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	public List<Map<String, Object>> getPendingReturns() {

		List<Map<String, Object>> list = new ArrayList<>();

		String sql = "SELECT " + "ct.transaction_id, " + "ct.receipt_number, " + "ct.customer_name, "
				+ "ct.contact_number, " + "ct.quantity_issued, "
				+ "COALESCE(SUM(cr.quantity_returned), 0) AS quantity_returned, "
				+ "ct.quantity_issued - COALESCE(SUM(cr.quantity_returned), 0) AS pending_quantity, " + "ct.issue_date "
				+ "FROM container_transactions ct " + "LEFT JOIN container_returns cr "
				+ "ON ct.transaction_id = cr.transaction_id " + "GROUP BY ct.transaction_id, " + "ct.receipt_number, "
				+ "ct.customer_name, " + "ct.contact_number, " + "ct.quantity_issued, " + "ct.issue_date "
				+ "HAVING pending_quantity > 0 " + "ORDER BY ct.issue_date DESC";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				Map<String, Object> row = new HashMap<>();

				row.put("receiptNumber", rs.getString("receipt_number"));
				row.put("customerName", rs.getString("customer_name"));
				row.put("contactNumber", rs.getString("contact_number"));
				row.put("quantityIssued", rs.getInt("quantity_issued"));
				row.put("quantityReturned", rs.getInt("quantity_returned"));
				row.put("pendingQuantity", rs.getInt("pending_quantity"));
				row.put("issueDate", rs.getTimestamp("issue_date"));

				list.add(row);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}
}
