
package com.packaging.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.packaging.dao.ContainerReturnsDAO;

@WebServlet("/PendingReturnsServlet")
public class PendingReturnsServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		if (req.getSession().getAttribute("staffId") == null) {
			resp.sendRedirect("login.jsp");
			return;
		}

		ContainerReturnsDAO dao = new ContainerReturnsDAO();

		List<Map<String, Object>> list = dao.getPendingReturns();

		req.setAttribute("pendingReturns", list);

		req.getRequestDispatcher("pending-returns.jsp").forward(req, resp);
	}
}
