<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Calculator Application</title>
<style>
			body{
			font-family:Arial;
			background:#f2f2f2;
			}
			
			.container{
			width:350px;
			margin:80px auto;
			padding:25px;
			background:white;
			border-radius:10px;
			box-shadow:0px 0px 10px gray;
			text-align:center;
			}
			
			input[type=number]{
			width:90%;
			padding:10px;
			margin:10px;
			font-size:18px;
			}
			
			input[type=submit]{
			width:60px;
			padding:10px;
			margin:5px;
			font-size:20px;
			background:#007bff;
			color:white;
			border:none;
			border-radius:5px;
			cursor:pointer;
			}
			
			input[type=submit]:hover{
			background:#0056b3;
			}
		</style>
		</head>
			<body>
			
			<div class="container">
			
				<h2>Calculator</h2>
				
				<form action="CalculatorServlet" method="post">
				
					<input type="number" name="num1" placeholder="Enter First Number" required>
					
					<input type="number" name="num2" placeholder="Enter Second Number" required>
					
					<br>
					<h3>Select Which Operation You Need to Done</h3>
					<input type="submit" name="operation" value="+">
					<input type="submit" name="operation" value="-">
					<input type="submit" name="operation" value="*">
					<input type="submit" name="operation" value="/">
				
				</form>
				
			</div>



		</body>
</html>