package com.packaging.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.packaging.dao.ContainerTransactionsDAO;
import com.packaging.dao.ContainerTypesDAO;
import com.packaging.model.ContainerTransaction;
import com.packaging.model.ContainerType;

@WebServlet("/IssueContainerServlet")
public class IssueContainerServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		ContainerTransactionsDAO transactionsDao = new ContainerTransactionsDAO();

		String receiptNumber = "RCP" + transactionsDao.getNextTransactionId();
		String customerName = req.getParameter("customerName");
		String contactNumber = req.getParameter("contactNumber");
		int containerTypeId = Integer.parseInt(req.getParameter("containerType"));
		int quantityIssued = Integer.parseInt(req.getParameter("quantityIssued"));

		HttpSession session = req.getSession();
		int staffId = (int) session.getAttribute("staffId");

		ContainerTransaction transaction = new ContainerTransaction();

		transaction.setReceiptNumber(receiptNumber);
		transaction.setCustomerName(customerName);
		transaction.setContactNumber(contactNumber);
		transaction.setQuantityIssued(quantityIssued);
		transaction.setContainerTypeId(containerTypeId);
		transaction.setStaffId(staffId);

		ContainerTypesDAO typeDao = new ContainerTypesDAO();
		ContainerType type = typeDao.getContainerTypeById(containerTypeId);
		double depositAmt = type.getDepositPerUnit() * quantityIssued;

		transaction.setDepositCollected(depositAmt);

		boolean status = transactionsDao.addTransaction(transaction);

		if (status) {

			req.setAttribute("receiptNumber", receiptNumber);
			req.setAttribute("customerName", customerName);
			req.setAttribute("contactNumber", contactNumber);
			req.setAttribute("quantityIssued", quantityIssued);
			req.setAttribute("depositCollected", depositAmt);
			req.setAttribute("containerType", type.getTypeName());
			req.setAttribute("depositPerUnit", type.getDepositPerUnit());
			req.getRequestDispatcher("transaction-receipt.jsp").forward(req, resp);

		} else {
			resp.sendRedirect("issue-container.jsp");
		}

	}

}
