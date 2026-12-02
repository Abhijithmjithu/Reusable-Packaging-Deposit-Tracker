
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
<title>Issue Container</title>

<link rel="stylesheet" href="style.css">
</head>

<body>

	<%@ include file="header.jsp"%>

	<main class="page-content">

		<div class="form-container">

			<h2>Issue Container</h2>

			<form action="IssueContainerServlet" method="post">

				<div class="form-group">

					<label for="customerName">Customer Name</label> <input type="text"
						id="customerName" name="customerName"
						placeholder="Enter customer name" required>

				</div>

				<div class="form-group">

					<label for="contactNumber">Contact Number</label> <input type="tel"
						id="contactNumber" name="contactNumber"
						placeholder="Enter customer contact number" required>

				</div>

				<div class="form-group">

					<label class="field-label">Container Type</label>

					<div class="radio-group">

						<label class="radio-option"> <input type="radio"
							name="containerType" value="1" required> <span>Small</span>
						</label> <label class="radio-option"> <input type="radio"
							name="containerType" value="2"> <span>Medium</span>
						</label> <label class="radio-option"> <input type="radio"
							name="containerType" value="3"> <span>Large</span>
						</label>

					</div>

				</div>

				<!-- Quantity -->
				<div class="form-group">

					<label for="quantityIssued">Quantity</label> <input type="number"
						id="quantityIssued" name="quantityIssued" min="1"
						placeholder="Enter quantity" required>

				</div>

				<!-- Submit Button -->
				<button type="submit" class="submit-btn">Issue Containers</button>

			</form>

		</div>

	</main>

	<%@ include file="footer.jsp"%>

</body>
</html>
