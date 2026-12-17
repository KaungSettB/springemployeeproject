<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Employee</title>
</head>

<body>

    <h2>Add Employee</h2>

    <form action="${pageContext.request.contextPath}/employees/add"
        method="post">

        Name:
        <input type="text" name="name" required>
        <br><br>

        DOB:
        <input type="date" name="dob" required>
        <br><br>

        Position:
        <input type="text" name="position" required>
        <br><br>

        Department:

        <select name="departmentId" required>

            <option value="">-- Select Department --</option>

            <c:forEach var="department" items="${departments}">

                <option value="${department.id}">
                    ${department.name}
                </option>

            </c:forEach>

        </select>

        <br><br>

        <input type="submit" value="Add">

    </form>

    <br>

    <a href="${pageContext.request.contextPath}/employees/list">
        Back to Employee List
    </a>

</body>
</html>