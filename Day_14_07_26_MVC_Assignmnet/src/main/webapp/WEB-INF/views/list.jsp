<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="jakarta.tags.core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student List</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
	crossorigin="anonymous">

</head>

<body class="bg-light">

	<div class="container mt-5">

		<h2 class="text-center mb-4">Student List</h2>

		<div class="mb-3">
			<a href="${pageContext.request.contextPath}/student/add"
				class="btn btn-success"> Add Student </a> <a
				href="${pageContext.request.contextPath}/" class="btn btn-primary">
				Home </a>
		</div>

		<table class="table table-bordered table-striped">

			<thead class="table-dark">
				<tr>
					<th>Roll No</th>
					<th>Name</th>
					<th>Course</th>
					<th width="280">Action</th>
				</tr>
			</thead>

			<tbody>

				<c:forEach items="${studentList}" var="student">

					<tr>

						<td>${student.rollNo}</td>
						<td>${student.name}</td>
						<td>${student.course}</td>

						<td><a
							href="${pageContext.request.contextPath}/student/update/${student.rollNo}"
							class="btn btn-warning btn-sm"> Update </a> <a
							href="${pageContext.request.contextPath}/student/delete/${student.rollNo}"
							class="btn btn-danger btn-sm"
							onclick="return confirm('Are you sure you want to delete this student?');">
								Delete </a> <a
							href="${pageContext.request.contextPath}/student/info/${student.rollNo}"
							class="btn btn-info btn-sm text-white"> Info </a></td>

					</tr>

				</c:forEach>

			</tbody>

		</table>

	</div>

</body>
</html>