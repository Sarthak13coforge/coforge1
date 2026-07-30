<%@page import="java.util.ArrayList"%>
<%@page import="com.coforge.model.Customer"%>
<%@page import="java.beans.Customizer"%>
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
	<h1>Customer Details</h1>

	<a class="btn btn-primary" href="add.jsp"> Add customer</a>
	<!-- 	<a class="btn btn-success" href="update.jsp"> Update customer</a> -->
	<!-- 	<a class="btn btn-danger" href="delete.jsp"> Delete customer</a> -->

	<%-- 	<h3>${customerList }</h3> --%>

	<%-- <% for(Customer c: customerList)
			out.println(c);
	
	%> --%>

	<table border="3" class="table table-striped">
		<tr>
			<th>Customer Id</th>
			<th>Customer Name</th>
			<th>City</th>
			<th>Actions</th>
			<th> Customer Information </th>
			
		</tr>

		<%
		ArrayList<Customer> customerList = (ArrayList<Customer>) request.getAttribute("customerList");
		for (Customer c : customerList) {
		%>
		<tr>
			<td><%=c.getCid()%></td>
			<td><%=c.getCname()%></td>
			<td><%=c.getCity()%></td>
			<td><a class="btn btn-success"
				href="update.jsp?cid=<%=c.getCid()%>&cname=<%=c.getCname()%>&city=<%=c.getCity()%>">
					Update customer</a> 
				<a class="btn btn-danger" href="delete.jsp?cid=<%=c.getCid()%>&cname=<%=c.getCname()%>&city=<%=c.getCity()%>">
					Delete customer</a></td>
			<td><a class="btn btn-primary" href="info.jsp"> Info</a>
			</td>
		</tr>
		<%
		}
		%>

	</table>

</body>
</html>