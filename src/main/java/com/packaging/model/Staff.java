package com.packaging.model;

public class Staff {

	private int staffId;
	private String staffName;
	private String email;
	private String password;

	public Staff() {
		super();
	}

	public Staff(int staffId, String staffName, String email, String password) {
		super();
		this.staffId = staffId;
		this.staffName = staffName;
		this.email = email;
		this.password = password;
	}

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getStaffName() {
		return staffName;
	}

	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	
}
