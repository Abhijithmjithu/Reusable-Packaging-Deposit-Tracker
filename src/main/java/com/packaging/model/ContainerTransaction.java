package com.packaging.model;

import java.sql.Timestamp;

public class ContainerTransaction {

	private int transactionId;
	private String receiptNumber;
	private String customerName;
	private String contactNumber;
	private int containerTypeId;
	private int staffId;
	private int quantityIssued;
	private double depositCollected;
	private Timestamp issueDate;

	public ContainerTransaction() {
	}

	public ContainerTransaction(int transactionId, String receiptNumber, String customerName, String contactNumber,
			int containerTypeId, int staffId, int quantityIssued, double depositCollected, Timestamp issueDate) {

		this.transactionId = transactionId;
		this.receiptNumber = receiptNumber;
		this.customerName = customerName;
		this.contactNumber = contactNumber;
		this.containerTypeId = containerTypeId;
		this.staffId = staffId;
		this.quantityIssued = quantityIssued;
		this.depositCollected = depositCollected;
		this.issueDate = issueDate;
	}

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public String getReceiptNumber() {
		return receiptNumber;
	}

	public void setReceiptNumber(String receiptNumber) {
		this.receiptNumber = receiptNumber;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public int getContainerTypeId() {
		return containerTypeId;
	}

	public void setContainerTypeId(int containerTypeId) {
		this.containerTypeId = containerTypeId;
	}

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public int getQuantityIssued() {
		return quantityIssued;
	}

	public void setQuantityIssued(int quantityIssued) {
		this.quantityIssued = quantityIssued;
	}

	public double getDepositCollected() {
		return depositCollected;
	}

	public void setDepositCollected(double depositCollected) {
		this.depositCollected = depositCollected;
	}

	public Timestamp getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(Timestamp issueDate) {
		this.issueDate = issueDate;
	}
}