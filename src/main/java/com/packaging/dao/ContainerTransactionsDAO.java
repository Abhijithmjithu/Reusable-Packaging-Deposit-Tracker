
package com.packaging.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.packaging.model.ContainerTransaction;
import com.packaging.util.DBConnection;

public class ContainerTransactionsDAO {

	public boolean addTransaction(ContainerTransaction transaction) {

		boolean status = false;

		String sql = "INSERT INTO container_transactions(receipt_number, customer_name, contact_number, container_type_id, staff_id, quantity_issued, deposit_collected) VALUES (?, ?, ?, ?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, transaction.getReceiptNumber());
			ps.setString(2, transaction.getCustomerName());
			ps.setString(3, transaction.getContactNumber());
			ps.setInt(4, transaction.getContainerTypeId());
			ps.setInt(5, transaction.getStaffId());
			ps.setInt(6, transaction.getQuantityIssued());
			ps.setDouble(7, transaction.getDepositCollected());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	public ContainerTransaction getTransactionByReceipt(String receiptNumber) {

		ContainerTransaction transaction = null;

		String sql = "SELECT * FROM container_transactions " + "WHERE receipt_number = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, receiptNumber);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				transaction = new ContainerTransaction();

				transaction.setTransactionId(rs.getInt("transaction_id"));
				transaction.setReceiptNumber(rs.getString("receipt_number"));
				transaction.setCustomerName(rs.getString("customer_name"));
				transaction.setContactNumber(rs.getString("contact_number"));
				transaction.setContainerTypeId(rs.getInt("container_type_id"));
				transaction.setStaffId(rs.getInt("staff_id"));
				transaction.setQuantityIssued(rs.getInt("quantity_issued"));
				transaction.setDepositCollected(rs.getDouble("deposit_collected"));
				transaction.setIssueDate(rs.getTimestamp("issue_date"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return transaction;
	}

	public int getNextTransactionId() {
		int nextId = 1;
		String sql = "select max(transaction_id) from container_transactions";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			if (rs.next()) {
				nextId = rs.getInt(1) + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return nextId;
	}

}
