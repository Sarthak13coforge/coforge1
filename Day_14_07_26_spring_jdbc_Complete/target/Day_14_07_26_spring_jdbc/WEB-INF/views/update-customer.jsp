<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>

<!DOCTYPE html>

<html>

<head>

<title>Update Customer</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
	crossorigin="anonymous">

</head>

<body>

<div class="container mt-5">

<h2>Update Customer</h2>

<form:form
action="${pageContext.request.contextPath}/customer/update"
method="post"
modelAttribute="customer">

<form:hidden path="cid"/>

<div class="mb-3">

<label>Name</label>

<form:input path="cName"
cssClass="form-control"/>

</div>

<div class="mb-3">

<label>City</label>

<form:input path="city"
cssClass="form-control"/>

</div>

<button class="btn btn-success">

Update

</button>

</form:form>

</div>

</body>

</html>