package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.model.Complaints;
import com.model.Residents;

@Repository
@Transactional
public class ComplaintDao {

	@Autowired
	SessionFactory sessionFactory;

	public void saveComplaints(Complaints complaints) {
		Session session = sessionFactory.getCurrentSession();

		session.persist(complaints);

	}

	public List<Complaints> getAllDetailsById(int userId) {
		Session session = sessionFactory.getCurrentSession();
		Query<Complaints> query = session.createQuery("From Complaints where userId=:userId", Complaints.class);
		query.setParameter("userId", userId);
		List<Complaints> list = query.list();
		return list;
	}

	public List<Complaints> getAllDetails() {
		Session session = sessionFactory.getCurrentSession();
		List<Complaints> list = session.createQuery("From Complaints", Complaints.class).list();
		return list;
	}

	public void updateComplaintsStatus(int complaintId) {
		Session session = sessionFactory.getCurrentSession();
		Query query = session.createQuery("update Complaints set status=:status where complaintId=:complaintId");
		query.setParameter("status", "completed");
		query.setParameter("complaintId", complaintId);
		query.executeUpdate();
	}

	public List<Complaints> getComplaintsById(int resId) {
		Session session = sessionFactory.getCurrentSession();
		Query<Complaints> query = session.createQuery("From Complaints where resId=:resId", Complaints.class);
		List<Complaints> list = query.setParameter("resId", resId).list();
		return list;

	}

	public Complaints getComplaintsOfResident(int complaintId) {
		Session session = sessionFactory.getCurrentSession();
		Complaints complaints = session.find(Complaints.class, complaintId);
		return complaints;
	}

	public void updateComplaintsOfResidents(Complaints complaints) {
		Session session = sessionFactory.getCurrentSession();
		Query query = session.createQuery(
			    "UPDATE Complaints c SET " +
			    "c.userId = :userId, " +
			    "c.category = :category, " +
			    "c.subject = :subject, " +
			    "c.description = :description, " +
			    "c.flatNo = :flatNo " +
			    "WHERE c.complaintId = :complaintId"
			);

		query.setParameter("userId", complaints.getUserId());
		query.setParameter("category", complaints.getCategory());
		query.setParameter("subject", complaints.getSubject());
		query.setParameter("description", complaints.getDescription());
		query.setParameter("flatNo",complaints.getFlatNo());
		query.setParameter("complaintId", complaints.getComplaintId());
		query.executeUpdate();
	}

	public void cancelComplaintsOfResidents(int complaintId) {
		Session session = sessionFactory.getCurrentSession();
		Query query = session.createQuery("delete from Complaints where complaintId=:complaintId");
		query.setParameter("complaintId", complaintId);
		query.executeUpdate();
	}
}
