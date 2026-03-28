package com.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "complaints")
public class Complaints {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int complaintId;

	private int userId;

	private String category;

	private String subject;

	private String description;

	private String status;

	private int flatNo;

	private int resId;

	public Complaints(int userId, String category, String subject, String description, String status, int flatNo,
			int resId) {
		super();
		this.userId = userId;
		this.category = category;
		this.subject = subject;
		this.description = description;
		this.status = status;
		this.flatNo = flatNo;
		this.resId = resId;
	}

	public Complaints() {
		super();
	}

	public Complaints(int complaintId, int userId, String category, String subject, String description, String status) {
		super();
		this.complaintId = complaintId;
		this.userId = userId;
		this.category = category;
		this.subject = subject;
		this.description = description;
		this.status = status;
	}

	public Complaints(int userId, String category, String subject, String description) {
		super();
		this.userId = userId;
		this.category = category;
		this.subject = subject;
		this.description = description;
	}

	public int getComplaintId() {
		return complaintId;
	}

	public void setComplaintId(int complaintId) {
		this.complaintId = complaintId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getFlatNo() {
		return flatNo;
	}

	public void setFlatNo(int flatNo) {
		this.flatNo = flatNo;
	}

	public int getResId() {
		return resId;
	}

	public void setResId(int resId) {
		this.resId = resId;
	}

	@Override
	public String toString() {
		return "Complaints [complaintId=" + complaintId + ", userId=" + userId + ", category=" + category + ", subject="
				+ subject + ", description=" + description + ", status=" + status + ", flatNo=" + flatNo + "]";
	}

}
