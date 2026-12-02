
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
<title>Dashboard</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

	<%@ include file="header.jsp"%>

	<main class="page-content">

		<div class="dashboard-container">

			<div class="dashboard-grid">

				<a href="issue-container.jsp" class="dashboard-card">
					<h3>Issue Containers</h3>
					<p>Issue reusable containers to customers.</p>
				</a> <a href="record-return.jsp" class="dashboard-card">
					<h3>Record Returns</h3>
					<p>Record returned containers and process refunds.</p>
				</a> <a href="PendingReturnsServlet" class="dashboard-card">
					<h3>Pending Returns</h3>
					<p>View transactions with containers yet to be returned.</p>
				</a> <a href="DailyReportServlet" class="dashboard-card">
					<h3>Daily Report</h3>
					<p>View daily issue and return summaries.</p>
				</a>

			</div>

		</div>

	</main>

	<%@ include file="footer.jsp"%>

</body>
</html>
