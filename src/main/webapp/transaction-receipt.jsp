
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%
if (session.getAttribute("staffId") == null) {
	response.sendRedirect("login.jsp");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Transaction Receipt</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

	<%@ include file="header.jsp"%>

	<main class="page-content">

		<div class="receipt-container">

			<div class="receipt-header">
				<h2>Reusable Packaging Tracker</h2>
				<h3>Container Issue Receipt</h3>
				<p>Thank you for choosing reusable packaging!</p>
			</div>

			<div class="receipt-details">

				<div class="receipt-row">
					<span>Receipt Number</span> <strong><%=request.getAttribute("receiptNumber")%></strong>
				</div>

				<div class="receipt-row">
					<span>Customer Name</span> <strong><%=request.getAttribute("customerName")%></strong>
				</div>

				<div class="receipt-row">
					<span>Contact Number</span> <strong><%=request.getAttribute("contactNumber")%></strong>
				</div>

				<div class="receipt-row">
					<span>Container Type</span> <strong><%=request.getAttribute("containerType")%></strong>
				</div>

				<div class="receipt-row">
					<span>Quantity Issued</span> <strong><%=request.getAttribute("quantityIssued")%></strong>
				</div>

				<div class="receipt-row">
					<span>Deposit Per Container</span> <strong>₹<%=request.getAttribute("depositPerUnit")%></strong>
				</div>

				<div class="receipt-row total-row">
					<span>Total Deposit Collected</span> <strong>₹<%=request.getAttribute("depositCollected")%></strong>
				</div>

				<div class="receipt-row">
					<span>Issued By</span> <strong><%=session.getAttribute("staffName")%></strong>
				</div>

			</div>

			<div class="receipt-footer">
				<p>Please keep this receipt for returning your containers.</p>
				<p>Thank you!</p>
			</div>

			<div class="receipt-actions">
				<button type="button" onclick="window.print()" class="submit-btn">Print
					Receipt</button>

				<a href="dashboard.jsp" class="back-link"> Back to Dashboard </a>
			</div>

		</div>

	</main>

	<%@ include file="footer.jsp"%>

</body>
</html>
