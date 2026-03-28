package com.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="residents")
public class Residents {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int resId;
	
	private String email;
	
	private String password;
	
	private String phone;
	
	private int flatNo;
	
	private String userName;
	
	public Residents(String email, String password, String phone, int flatNo, String userName) {
		super();
		this.email = email;
		this.password = password;
		this.phone = phone;
		this.flatNo = flatNo;
		this.userName = userName;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public Residents() {
		
	}

	public Residents(int resId, String email, String password, String phone, int flatNo) {
		super();
		this.resId = resId;
		this.email = email;
		this.password = password;
		this.phone = phone;
		this.flatNo = flatNo;
	}

	public Residents(String email, String password, String phone, int flatNo) {
		super();
		this.email = email;
		this.password = password;
		this.phone = phone;
		this.flatNo = flatNo;
	}

	public int getResId() {
		return resId;
	}

	public void setResId(int resId) {
		this.resId = resId;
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

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public int getFlatNo() {
		return flatNo;
	}

	public void setFlatNo(int flatNo) {
		this.flatNo = flatNo;
	}

	@Override
	public String toString() {
		return "Residents [resId=" + resId + ", email=" + email + ", password=" + password + ", phone=" + phone
				+ ", flatNo=" + flatNo + "]";
	}
	
	
}
