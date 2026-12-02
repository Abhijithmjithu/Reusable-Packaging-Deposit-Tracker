
package com.packaging.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.packaging.dao.ContainerTransactionsDAO;
import com.packaging.dao.ContainerTypesDAO;
import com.packaging.dao.ContainerReturnsDAO;

import com.packaging.model.ContainerReturn;
import com.packaging.model.ContainerTransaction;
import com.packaging.model.ContainerType;

@WebServlet("/RecordReturnServlet")
public class RecordReturnServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String receiptNumber = req.getParameter("receiptNumber");

		int quantityReturned = Integer.parseInt(req.getParameter("quantityReturned"));

		ContainerTransactionsDAO transactionDao = new ContainerTransactionsDAO();

		ContainerTransaction transaction = transactionDao.getTransactionByReceipt(receiptNumber);

		if (transaction == null) {

			req.setAttribute("errorMessage", "Receipt number not found. Please check and try again.");

			req.getRequestDispatcher("record-return.jsp").forward(req, resp);
			return;
		}

		int transactionId = transaction.getTransactionId();

		ContainerReturnsDAO returnDao = new ContainerReturnsDAO();

		int alreadyReturned = returnDao.getTotalReturnedQuantity(transactionId);

		int pendingQuantity = transaction.getQuantityIssued() - alreadyReturned;

		if (quantityReturned > pendingQuantity) {
			req.setAttribute("errorMessage", "Only " + pendingQuantity + " containers are pending!");

			req.getRequestDispatcher("record-return.jsp").forward(req, resp);
			return;
		}

		ContainerTypesDAO typeDao = new ContainerTypesDAO();

		ContainerType type = typeDao.getContainerTypeById(transaction.getContainerTypeId());

		double refundAmt = type.getDepositPerUnit() * quantityReturned;

		ContainerReturn containerReturn = new ContainerReturn();

		containerReturn.setTransactionId(transactionId);
		containerReturn.setQuantityReturned(quantityReturned);
		containerReturn.setRefundAmount(refundAmt);

		boolean status = returnDao.addReturn(containerReturn);

		if (status) {

			req.setAttribute("receiptNumber", receiptNumber);
			req.setAttribute("quantityReturned", quantityReturned);
			req.setAttribute("refundAmount", refundAmt);
			req.setAttribute("pendingQuantity", pendingQuantity - quantityReturned);

			req.getRequestDispatcher("return-success.jsp").forward(req, resp);

		} else {

			req.setAttribute("errorMessage", "Unable to record the return. Please try again!");

			req.getRequestDispatcher("record-return.jsp").forward(req, resp);
		}
	}
}
