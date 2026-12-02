
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Staff Login</title>

<link rel="stylesheet" href="style.css">
</head>

<body class="login-page">

	<div class="form-container login-container">

		<h2>Reusable Packaging Tracker</h2>

		<h3>Staff Login</h3>

		<%
		String errorMessage = (String) request.getAttribute("errorMessage");
		if (errorMessage != null) {
		%>
		<div class="login-error">
			<%=errorMessage%>
		</div>
		<%
		}
		%>

		<form action="StaffLoginServlet" method="post">

			<div class="form-group">
				<label for="email">Email</label> <input type="email" id="email"
					name="email" placeholder="Enter your email" required>
			</div>

			<div class="form-group">
				<label for="password">Password</label> <input type="password"
					id="password" name="password" placeholder="Enter your password"
					required>
			</div>

			<button type="submit" class="submit-btn">Login</button>

		</form>

		<p class="login-footer">Staff Access Only</p>

	</div>

</body>
</html>
