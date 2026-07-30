<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Result App</title>
		

</head>
		<body>
		
	<%
		if(request.getAttribute("error") != null){
	%>
	
		<h2>${error}</h2>
	
	<%
		}else{
	%>
	
		<h2>Result = ${num1} ${operation} ${num2} = ${result}</h2>
		
	<%
		}
	%>
	
	<br><br>

<a href="calculator.jsp">Back</a>
	
			
</body>
</html>