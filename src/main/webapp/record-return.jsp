<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%
if (session.getAttribute("staffId") == null) {
	response.sendRedirect("login.jsp");
	return;
}

String errorMessage = (String) request.getAttribute("errorMessage");

%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Record Returns</title>

<link rel="stylesheet" href="style.css">
</head>

<body>

	<%@ include file="header.jsp"%>

	<main class="page-content">

		<div class="form-container">

			<h2>Record Container Returns</h2>
			
			<% if (errorMessage != null) { %>

                <div class="error-message">
                    <%= errorMessage %>
                </div>

            <% } %>

			<form action="RecordReturnServlet" method="post">

				<!-- Receipt Number -->
				<div class="form-group">

					<label for="receiptNumber">Receipt Number</label> <input
						type="text" id="receiptNumber" name="receiptNumber"
						placeholder="Enter customer receipt number" required>

				</div>

				<!-- Quantity Returned -->
				<div class="form-group">

					<label for="quantityReturned">Quantity Returned</label> <input
						type="number" id="quantityReturned" name="quantityReturned"
						min="1" placeholder="Enter returned quantity" required>

				</div>

				<button type="submit" class="submit-btn">Record Return</button>

			</form>

		</div>

	</main>

	<%@ include file="footer.jsp"%>

</body>
</html>
