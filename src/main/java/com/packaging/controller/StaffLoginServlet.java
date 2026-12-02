package com.packaging.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.packaging.dao.StaffDAO;
import com.packaging.model.Staff;

@WebServlet("/StaffLoginServlet")
public class StaffLoginServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String email = req.getParameter("email");
		String password = req.getParameter("password");

		StaffDAO dao = new StaffDAO();

		Staff staff = dao.login(email, password);

		if (staff != null) {

			System.out.println("logged in");

			HttpSession session = req.getSession();

			session.setAttribute("staffId", staff.getStaffId());
			session.setAttribute("email", staff.getEmail());
			session.setAttribute("staffName", staff.getStaffName());

			resp.sendRedirect("dashboard.jsp");
			System.out.println("Forwarded to Dashboard");
		} else {
			req.setAttribute("errorMessage", "Invalid email or password.");
			req.getRequestDispatcher("login.jsp").forward(req, resp);
		}
	}

}