<%@page import="jakarta.servlet.http.HttpSession"%>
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
<!-- <h1> Welcome Page </h1> -->
<!--  false bez we run the login existing session  -->
<% 	
// response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
// response.setHeader("Pragma", "no-cache");
// response.setDateHeader("Expires", 0);




String email=null;	
HttpSession session1= request.getSession(false);

	if(session1!=null){
	 email = (String) session1.getAttribute("email");
	 System.out.println(session.getId());
		System.out.println(session.getCreationTime());
	 out.println("Welcome user email: " + email);
	 
	%>
	<a href="LogoutServlet">Logout</a>
	<% 
		}
		else{
			response.sendRedirect("login.jsp");
		}
	%>



</body>
</html>