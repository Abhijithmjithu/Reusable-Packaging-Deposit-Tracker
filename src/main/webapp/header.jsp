
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%
String staffName = (String) session.getAttribute("staffName");
%>

<header class="main-header">

	<div class="header-top">
		<h2>Reusable Packaging Tracker</h2>

		<h3>
			Welcome,
			<%=staffName%>
		</h3>
	</div>

	<nav class="navbar">
		<a href="dashboard.jsp">Dashboard</a> <a href="issue-container.jsp">Issue
			Container</a> <a href="record-return.jsp">Record Returns</a> <a
			href="PendingReturnsServlet">Pending Returns</a> <a
			href="DailyReportServlet">Daily Report</a> <a href="LogoutServlet"
			class="logout-btn">Logout</a>
	</nav>

</header>
