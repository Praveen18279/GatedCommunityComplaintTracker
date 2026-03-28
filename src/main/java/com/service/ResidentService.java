package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dao.ResidentDao;
import com.model.Residents;

@Service
@Transactional
public class ResidentService {
	
	@Autowired
	private ResidentDao residentDao;

	public void save(Residents residents) {
		residentDao.saveResident(residents);
	}
	
	public Residents getDetailsByUserName(String userName) {
		Residents residentsByUserName = residentDao.getResidentsByUserName(userName);
		return residentsByUserName;
	}

}
