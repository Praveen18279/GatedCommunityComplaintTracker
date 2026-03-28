package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;


//import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.model.User;

@Repository
@Transactional
public class UserDao {

	@Autowired
	SessionFactory sessionFactory;
	
	

	public User getAllDetails(String userName, String password) {
		Session session = sessionFactory.getCurrentSession();
		Query<User> query = session.createQuery("from User where userName=:userName And password=:password",User.class);
		query.setParameter("userName", userName);
		query.setParameter("password", password);
		return query.uniqueResult();
		
	}
	
	public User getById(int id) {
		Session session = sessionFactory.getCurrentSession();
		User user = session.find(User.class,id );
		return user;
	}
	
	public void saveDetails(User user) {
		Session session = sessionFactory.getCurrentSession();
		session.persist(user);
		
	 
	}

}
