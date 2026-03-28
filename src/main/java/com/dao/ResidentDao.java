package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.model.Residents;

@Repository
@Transactional
public class ResidentDao {

	@Autowired
	SessionFactory sessionFactory;
	
	
	public void saveResident(Residents residents) {
		Session session = sessionFactory.getCurrentSession();
		
		session.persist(residents);
	}
	
	public Residents getResidentsByUserName(String userName) {
		Session session = sessionFactory.getCurrentSession();
		  Query<Residents> query = session.createQuery("from Residents where userName=:userName",Residents.class);
		  query.setParameter("userName", userName);
		  
		  
		  return query.uniqueResult();
		
	}
}
