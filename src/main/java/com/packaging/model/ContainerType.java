package com.packaging.model;

public class ContainerType {

	private int containerTypeId;
	private String typeName;
	private double depositPerUnit;

	public ContainerType() {
		super();
	}

	public ContainerType(int containerTypeId, String typeName, double depositPerUnit) {
		super();
		this.containerTypeId = containerTypeId;
		this.typeName = typeName;
		this.depositPerUnit = depositPerUnit;
	}

	public int getContainerTypeId() {
		return containerTypeId;
	}

	public void setContainerTypeId(int containerTypeId) {
		this.containerTypeId = containerTypeId;
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	public double getDepositPerUnit() {
		return depositPerUnit;
	}

	public void setDepositPerUnit(double depositPerUnit) {
		this.depositPerUnit = depositPerUnit;
	}

}
