
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List, java.util.Map"%>

<%
if (session.getAttribute("staffId") == null) {
	response.sendRedirect("login.jsp");
	return;
}

List<Map<String, Object>> list = (List<Map<String, Object>>) request.getAttribute("pendingReturns");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Pending Returns</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

	<%@ include file="header.jsp"%>

	<main class="page-content">

		<div class="table-container">

			<h2>Pending Container Returns</h2>

			<p class="form-description">Customers who have not returned all
				their containers.</p>

			<div class="table-wrapper">

				<table class="data-table">

					<thead>
						<tr>
							<th>Receipt Number</th>
							<th>Customer Name</th>
							<th>Contact Number</th>
							<th>Quantity Issued</th>
							<th>Quantity Returned</th>
							<th>Pending Quantity</th>
							<th>Issue Date</th>
						</tr>
					</thead>

					<tbody>

						<%
						if (list != null && !list.isEmpty()) {

							for (Map<String, Object> row : list) {
						%>

						<tr>
							<td><%=row.get("receiptNumber")%></td>

							<td><%=row.get("customerName")%></td>

							<td><%=row.get("contactNumber")%></td>

							<td><%=row.get("quantityIssued")%></td>

							<td><%=row.get("quantityReturned")%></td>

							<td class="pending-count"><%=row.get("pendingQuantity")%></td>

							<td><%=row.get("issueDate")%></td>
						</tr>

						<%
						}

						} else {
						%>

						<tr>
							<td colspan="7" style="text-align: center;">No pending
								returns found.</td>
						</tr>

						<%
						}
						%>

					</tbody>

				</table>

			</div>

		</div>

	</main>

	<%@ include file="footer.jsp"%>

</body>
</html>
