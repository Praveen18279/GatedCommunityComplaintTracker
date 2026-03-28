package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dao.UserDao;
import com.model.Residents;
import com.model.User;

@Service
@Transactional
public class UserService {

	@Autowired
	private UserDao userDao;
	
	public User getDetails(String userName, String password) {
		User user = userDao.getAllDetails(userName,password);
		
		
		return user;
	}
	
	public User getById(int id) {
		User byId = userDao.getById(id);
		return byId;
	}

	public void saveUser(User user) {
	 userDao.saveDetails(user);	
	
	}
	
	
}
