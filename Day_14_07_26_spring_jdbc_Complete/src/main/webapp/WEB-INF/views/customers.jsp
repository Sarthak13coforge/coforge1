<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>

<head>

<title>Customers</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
	crossorigin="anonymous">

</head>

<body>

	<div class="container mt-5">

		<h2>Customer List</h2>

		<a href="${pageContext.request.contextPath}/customer/add"
			class="btn btn-success mb-3"> Add Customer </a>

		<table class="table table-bordered table-hover">

			<tr>

				<th>ID</th>
				<th>Name</th>
				<th>City</th>
				<th>Action</th>

			</tr>

			<c:forEach items="${customers}" var="c">

				<tr>

					<td>${c.cid}</td>
					<td>${c.cname}</td>
					<td>${c.city}</td>

					<td><a
						href="${pageContext.request.contextPath}/customer/update/${c.cid}"
						class="btn btn-warning"> Update </a> <a
						href="${pageContext.request.contextPath}/customer/delete/${c.cid}"
						class="btn btn-danger"> Delete </a></td>

				</tr>

			</c:forEach>

		</table>

	</div>

</body>

</html>