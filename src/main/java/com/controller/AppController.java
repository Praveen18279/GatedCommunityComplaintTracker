package com.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.model.Complaints;
import com.model.Residents;
import com.model.User;
import com.service.ComplaintsService;
import com.service.ResidentService;
import com.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class AppController {

	@Autowired
	private UserService userService;

	@Autowired
	private ResidentService residentService;

	@Autowired
	private ComplaintsService complaintsService;

	@GetMapping("/enter")
	public String entry() {
		return "Entry";

	}
	

	@PostMapping("/login1")
	public String login1() {
		return "home";
	}

	@PostMapping("/Home")
	public String homepageOfResident(){
		return "Resident";
	}
	
	@PostMapping("/HomeOfAdmin")
	public String home() {
		return "Admin";
		
	}
	@GetMapping("/hi")
	public String hello() {
		return "home";
	}

	@GetMapping("/signup")
	public String signUp() {
		return "SignUp";
	}

	@PostMapping("/login")
	public String login(HttpServletRequest req) {
		String userName = req.getParameter("UserName");
		String password = req.getParameter("password");
		User user = userService.getDetails(userName, password);
		HttpSession session = req.getSession();

		if (user != null) {
			session.setAttribute("UserName", userName);
			if (user.getRole().equals("admin"))
				return "Admin";
			else if (user.getRole().equals("resident")) {

				return "Resident";
			}
		}

		return "null";

	}

	@PostMapping("/signUp1")
	public String signup(HttpServletRequest req) {
		String userName = req.getParameter("UserName");
		String password = req.getParameter("password");
		String phone = req.getParameter("phone");
		String email = req.getParameter("email");
		String parameter = req.getParameter("flatNo");
		int flatNo = Integer.parseInt(parameter);
		Residents residents = new Residents();
		residents.setUserName(userName);
		residents.setPassword(password);
		residents.setPhone(phone);
		residents.setEmail(email);
		residents.setFlatNo(flatNo);
		residentService.save(residents);
		User user = new User(userName, password, "resident");

		userService.saveUser(user);

		HttpSession session = req.getSession(true);
		session.setAttribute("Id", residents.getResId());
		session.setAttribute("userName", residents.getUserName());
		session.setAttribute("password", residents.getPassword());

		return "home";
	}

	@GetMapping("/Complaints11")
	public String complaint(HttpServletRequest req) {
		List<Complaints> list = complaintsService.getData();
		HttpSession session = req.getSession();
		session.setAttribute("list", list);
		return "ViewComplaintsOfAdmin";

	}

	@PostMapping("/RaiseComplaints")
	public String raiseComplaint(HttpServletRequest req,Model model) {
		String parameter = req.getParameter("userId");
		int userId = Integer.parseInt(parameter);
		String parameter2 = req.getParameter("flatNo");
		int resId = Integer.parseInt(req.getParameter("resId"));
		int flatNo = Integer.parseInt(parameter2);
		String category = req.getParameter("category");
		String subject = req.getParameter("subject");
		String description = req.getParameter("description");
		Complaints complaints = new Complaints();
		complaints.setUserId(userId);
		complaints.setResId(resId);
		complaints.setFlatNo(flatNo);
		complaints.setCategory(category);
		complaints.setSubject(subject);
		complaints.setDescription(description);
		complaints.setStatus("pending");
		complaintsService.saveComplaints(complaints);
		
		List<Complaints> detailsByUserId = complaintsService.getDetailsBy(userId);
		
		model.addAttribute("ComplaintsOfResident",detailsByUserId);
		return "ViewComplaints";
	}

	@GetMapping("/Complaints")
	public String complaints() {
		return "Complaints";
	}

	@GetMapping("/Update")
	public String updatingComplaintsStatus(HttpServletRequest req) {
		int complaintId = Integer.parseInt(req.getParameter("complaintId"));
		complaintsService.updateComplaintsStaus(complaintId);
		Complaints complaintsOfResident = complaintsService.getComplaintsOfResident(complaintId);
		
		return "UpdatedComplaintStatusInterface";
	}

	@GetMapping("/ComplaintsbyResident")
	public String complaintsOfResidents(HttpServletRequest req) {
		HttpSession session = req.getSession();
		String userName = (String) session.getAttribute("UserName");
		Residents residents = residentService.getDetailsByUserName(userName);

		int resId = residents.getResId();
		List<Complaints> complaintById = complaintsService.getComplaintById(resId);
		session.setAttribute("ComplaintsOfResident", complaintById);

		return "ViewComplaintsOfResident";

	}

	@GetMapping("/UpdateComplaint")
	public String getComplaintsOfResident(HttpServletRequest req, Model model) {
		int complaintId = Integer.parseInt(req.getParameter("complaintId"));
		Complaints complaints = complaintsService.getComplaintsOfResident(complaintId);
		model.addAttribute("complaints",complaints);

		return "UpdateComplaintsOfResident";

	}
	
	@PostMapping("/updateResidentComplaints")
	public String updateResidentsComplaints(HttpServletRequest req, Model model) {
		int complaintId = Integer.parseInt(req.getParameter("complaintId"));
		int userId = Integer.parseInt(req.getParameter("userId"));
		String category = req.getParameter("category");
		String subject = req.getParameter("subject");
		String description = req.getParameter("description");
		int flatNo = Integer.parseInt(req.getParameter("flatNo"));
		int resId = Integer.parseInt(req.getParameter("resId"));
		Complaints complaints = new Complaints();
		complaints.setComplaintId(complaintId);
		complaints.setUserId(userId);
		complaints.setCategory(category);
		complaints.setSubject(subject);
		complaints.setDescription(description);
		complaints.setFlatNo(flatNo);
		complaintsService.updateComplaintsOfResidents(complaints);
		List<Complaints> complaintsByResId = complaintsService.getComplaintById(resId);
		HttpSession session = req.getSession();
		session.setAttribute("ComplaintsOfResident", complaintsByResId);
		return "UpdateInterface";
	}
	
	@GetMapping("/viewComplaintsHistory")
	public String viewComplaintHistory(HttpServletRequest req) {
		HttpSession session = req.getSession();
		String userName =(String) session.getAttribute("UserName");
		Residents detailsByUserName = residentService.getDetailsByUserName(userName);
		int resId = detailsByUserName.getResId();
		List<Complaints> complaintByIdResId = complaintsService.getComplaintById(resId);
		session.setAttribute("listOfComplaintsOfResident", complaintByIdResId);
		return "ViewComplaintHistory";
	}
	
	@GetMapping("/CancelComplaint")
	public String CancelComplaintsOfResidents(HttpServletRequest req) {
		HttpSession session = req.getSession();
		int complaintId = Integer.parseInt(req.getParameter("complaintId"));
		complaintsService.cancelComplaintsOfResident(complaintId);
		 Complaints cRByCId = complaintsService.getComplaintsOfResident(complaintId);
		session.setAttribute("ComplaintsOfResident", cRByCId);
		return "CancelInterface";
		
	}

}
	
