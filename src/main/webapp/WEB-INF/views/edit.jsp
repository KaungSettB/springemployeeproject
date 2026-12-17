<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Employee</title>
</head>

<body>

	<h2>Edit Employee</h2>

	<form action="${pageContext.request.contextPath}/employees/update"
		method="post">

		<input type="hidden" name="id" value="${employee.id}"> Name: <input
			type="text" name="name" value="${employee.name}" required> <br>
		<br> DOB: <input type="date" name="dob" value="${employee.dob}"
			required> <br>
		<br> Position: <input type="text" name="position"
			value="${employee.position}" required> <br>
		<br> Department: <select name="departmentId" required>

			<option value="">-- Select Department --</option>

			<c:forEach var="department" items="${departments}">

				<option value="${department.id}"
					${department.id == employee.departmentId ? 'selected' : ''}>

					${department.name}</option>

			</c:forEach>

		</select> <br>
		<br> <input type="submit" value="Update">

	</form>

	<br>

	<a href="${pageContext.request.contextPath}/employees/list"> Back
		to Employee List </a>

</body>
</html>