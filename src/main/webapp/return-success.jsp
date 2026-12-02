
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%
if (session.getAttribute("staffId") == null) {
	response.sendRedirect("login.jsp");
	return;
}

String receiptNumber = (String) request.getAttribute("receiptNumber");
Integer quantityReturned = (Integer) request.getAttribute("quantityReturned");
Double refundAmount = (Double) request.getAttribute("refundAmount");
Integer pendingQuantity = (Integer) request.getAttribute("pendingQuantity");

if (receiptNumber == null || quantityReturned == null || refundAmount == null || pendingQuantity == null) {
	response.sendRedirect("record-return.jsp");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Return Successful</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

	<%@ include file="header.jsp"%>

	<main class="page-content">

		<div class="receipt-container">

			<div class="receipt-header">
				<h2>Return Successful!</h2>
				<p>Container return has been recorded successfully.</p>
			</div>

			<div class="receipt-details">

				<div class="receipt-row">
					<span>Receipt Number</span> <strong><%=receiptNumber%></strong>
				</div>

				<div class="receipt-row">
					<span>Quantity Returned</span> <strong><%=quantityReturned%></strong>
				</div>

				<div class="receipt-row total-row">
					<span>Refund Amount</span> <strong>₹<%=refundAmount%></strong>
				</div>

				<div class="receipt-row">
					<span>Remaining Pending Quantity</span> <strong><%=pendingQuantity%></strong>
				</div>

			</div>

			<div class="receipt-footer">
				<p>Thank you for returning your reusable containers!</p>
			</div>

			<div class="receipt-actions">

				<button type="button" onclick="window.print()" class="submit-btn">
					Print Return Receipt</button>

				<a href="record-return.jsp" class="back-link"> Record Another
					Return </a> <a href="dashboard.jsp" class="back-link"> Back to
					Dashboard </a>

			</div>

		</div>

	</main>

	<%@ include file="footer.jsp"%>

</body>
</html>
