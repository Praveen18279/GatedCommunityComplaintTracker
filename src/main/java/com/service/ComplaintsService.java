package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dao.ComplaintDao;
import com.dao.UserDao;
import com.model.Complaints;
import com.model.Residents;

@Service
@Transactional
public class ComplaintsService {

	@Autowired
	private ComplaintDao complaintsDao;

	public void saveComplaints(Complaints complaints) {
		complaintsDao.saveComplaints(complaints);
	}

	public List<Complaints> getDetailsBy(int userId) {
		List<Complaints> allDetailsById = complaintsDao.getAllDetailsById(userId);
		return allDetailsById;

	}

	public List<Complaints> getData() {
		List<Complaints> allDetails = complaintsDao.getAllDetails();
		return allDetails;
	}

	public void updateComplaintsStaus(int complaintId) {
		complaintsDao.updateComplaintsStatus(complaintId);
	}

	public List<Complaints> getComplaintById(int resId) {
		List<Complaints> complaintsById = complaintsDao.getComplaintsById(resId);
		return complaintsById;

	}

	public Complaints getComplaintsOfResident(int complaintId) {
		Complaints complaintsOfResident = complaintsDao.getComplaintsOfResident(complaintId);
		return complaintsOfResident;
	}

	public void updateComplaintsOfResidents(Complaints complaints) {

		complaintsDao.updateComplaintsOfResidents(complaints);
	}

	public void cancelComplaintsOfResident(int complaintId) {
		complaintsDao.cancelComplaintsOfResidents(complaintId);
	}
}
