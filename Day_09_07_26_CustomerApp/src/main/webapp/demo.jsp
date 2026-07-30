<%@page import="java.util.Arrays"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.io.PrintWriter"%>   <!-- page directive -->
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">

<body>

	<%PrintWriter pw = response.getWriter(); %>

	<%pw.println("this is a jsp page using scriplet"); %>
<%-- 	<%out.println("this is a jsp page using scriplet"); %>		<!--jsp scriplet  --> --%>
	<br>
	
	<%! int a=6, b=8; %>  <!--jsp decleration  -->
	
	<%= a+b %>		<!--jsp expression -->
	<%! Integer arr[] = {1,2,3,4,5,6,7,8}; %>
	<%List<Integer> alist =Arrays.asList(arr); %>
	<%pw.println(alist);%>
	
	
	<%for(Integer i=0; i<arr.length;i++)
		pw.println(i);
	%>
		
</body>
</html>