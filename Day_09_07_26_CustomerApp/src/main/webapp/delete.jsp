<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">

</head>
<body>
<h1> Delete customer</h1>

<form action="DeleteCustomerServlet">

Customer Id
<input type="text" name="cid"
value="<%=request.getParameter("cid")%>" readonly>

<br><br>

Customer Name
<input type="text"
value="<%=request.getParameter("cname")%>"
readonly>

<br><br>

City
<input type="text"
value="<%=request.getParameter("city")%>"
readonly>

<br><br>

<h3>Are you sure you want to delete this customer?</h3>

<input type="submit" value="Delete">

</form>
</body>
</html>