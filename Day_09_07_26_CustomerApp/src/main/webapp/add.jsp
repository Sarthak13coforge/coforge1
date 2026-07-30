<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
	crossorigin="anonymous">

</head>
<body>

	<h1>Customer Form</h1>
	<form action = "AddCustomerServlet">
		<div class="form-group">
			<label for="cid"> Customer Id</label> 
			<input type="text" id="cid"
               name="cid" class="form-control" >
				
		</div>
		<div class="form-group">
			<label for="cname"> Customer Name</label> 
			<input type="text" id="cname"
               name="cname"class="form-control" >
				
		</div>
		<div class="form-group">
			<label for="city"> Customer City</label> 
			<input type="text" id="city"
               name="city"class="form-control" >
				
		</div>
		<button type="submit" class="btn btn-primary">Submit</button>
	</form>

</body>
</html>