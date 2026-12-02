
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.Map"%>

<%
if (session.getAttribute("staffId") == null) {
	response.sendRedirect("login.jsp");
	return;
}

Map<String, Object> report = (Map<String, Object>) request.getAttribute("dailyReport");

Object reportDate = request.getAttribute("reportDate");

if (report == null) {
	response.sendRedirect("DailyReportServlet");
	return;
}
%>

<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>Daily Report</title>

<link rel="stylesheet" href="style.css">
</head>

<body>

	<%@ include file="header.jsp"%>

	<main class="page-content">

		<div class="table-container report-container">

			<h2>Daily Report</h2>

			<p class="report-date">
				Report Date:
				<%=reportDate%>
			</p>

			<div class="report-grid">

				<div class="report-card">
					<h3>Issue Transactions</h3>
					<p><%=report.get("totalTransactions")%></p>
				</div>

				<div class="report-card">
					<h3>Containers Issued</h3>
					<p><%=report.get("totalIssued")%></p>
				</div>

				<div class="report-card">
					<h3>Total Deposit Collected</h3>
					<p>
						₹
						<%=String.format("%.2f", report.get("totalDeposit"))%>
					</p>
				</div>

				<div class="report-card">
					<h3>Return Transactions</h3>
					<p><%=report.get("totalReturnTransactions")%></p>
				</div>

				<div class="report-card">
					<h3>Containers Returned</h3>
					<p><%=report.get("totalReturned")%></p>
				</div>

				<div class="report-card">
					<h3>Total Refund</h3>
					<p>
						₹
						<%=String.format("%.2f", report.get("totalRefund"))%>
					</p>
				</div>

			</div>

		</div>

	</main>

	<%@ include file="footer.jsp"%>

</body>
</html>
