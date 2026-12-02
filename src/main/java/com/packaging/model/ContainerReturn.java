package com.packaging.model;

import java.sql.Timestamp;

public class ContainerReturn {

	private int transactionId;
	private int returnId;
	private int quantityReturned;
	private double refundAmount;
	private Timestamp returnDate;

	public ContainerReturn() {
		super();
	}

	public ContainerReturn(int transactionId, int returnId, int quantityReturned, double refundAmount,
			Timestamp returnDate) {
		super();
		this.transactionId = transactionId;
		this.returnId = returnId;
		this.quantityReturned = quantityReturned;
		this.refundAmount = refundAmount;
		this.returnDate = returnDate;
	}

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public int getReturnId() {
		return returnId;
	}

	public void setReturnId(int returnId) {
		this.returnId = returnId;
	}

	public int getQuantityReturned() {
		return quantityReturned;
	}

	public void setQuantityReturned(int quantityReturned) {
		this.quantityReturned = quantityReturned;
	}

	public double getRefundAmount() {
		return refundAmount;
	}

	public void setRefundAmount(double refundAmount) {
		this.refundAmount = refundAmount;
	}

	public Timestamp getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(Timestamp returnDate) {
		this.returnDate = returnDate;
	}

	

}
