<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Student</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
	crossorigin="anonymous">

</head>

<body class="bg-light">

	<div class="container mt-5">

		<div class="card shadow">

			<div class="card-header bg-success text-white">
				<h3 class="text-center">Add Student</h3>
			</div>

			<div class="card-body">

				<form:form action="create" method="post" modelAttribute="student">

					<div class="mb-3">
						<label class="form-label">Roll Number</label>
						<form:input path="rollNo" cssClass="form-control" />
					</div>

					<div class="mb-3">
						<label class="form-label">Student Name</label>
						<form:input path="name" cssClass="form-control" />
					</div>

					<div class="mb-3">
						<label class="form-label">Course</label>
						<form:input path="course" cssClass="form-control" />
					</div>

					<div class="mb-3">
						<label class="form-label">Branch</label>
						<form:input path="branch" cssClass="form-control" />
					</div>

					<div class="mb-3">
						<label class="form-label">Address</label>
						<form:textarea path="address" cssClass="form-control" rows="3" />
					</div>

					<div class="mb-3">
						<label class="form-label">Mobile Number</label>
						<form:input path="mobile" cssClass="form-control" maxlength="10" />
					</div>

					<div class="mb-3">
						<label class="form-label">Fees</label>
						<form:input path="fees" cssClass="form-control" />
					</div>

					<button type="submit" class="btn btn-success">Save Student
					</button>

					<a href="${pageContext.request.contextPath}/student"
						class="btn btn-secondary"> Back </a>

					<a href="${pageContext.request.contextPath}/"
						class="btn btn-primary"> Home </a>

				</form:form>

			</div>

		</div>

	</div>

</body>
</html>