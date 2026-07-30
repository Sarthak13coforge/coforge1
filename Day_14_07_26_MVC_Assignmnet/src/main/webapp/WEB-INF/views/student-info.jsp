<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>


<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">

</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-info text-white">
            <h3 class="text-center">Student Details</h3>
        </div>

        <div class="card-body">

            <table class="table table-bordered table-hover">

                <tr>
                    <th width="30%">Roll Number</th>
                    <td>${student.rollNo}</td>
                </tr>

                <tr>
                    <th>Student Name</th>
                    <td>${student.name}</td>
                </tr>

                <tr>
                    <th>Course</th>
                    <td>${student.course}</td>
                </tr>

                <tr>
                    <th>Branch</th>
                    <td>${student.branch}</td>
                </tr>

                <tr>
                    <th>Address</th>
                    <td>${student.address}</td>
                </tr>

                <tr>
                    <th>Mobile Number</th>
                    <td>${student.mobile}</td>
                </tr>

                <tr>
                    <th>Fees</th>
                    <td>₹ ${student.fees}</td>
                </tr>

            </table>

            <a href="${pageContext.request.contextPath}/student"
               class="btn btn-secondary">
                Back
            </a>

            <a href="${pageContext.request.contextPath}/"
               class="btn btn-primary">
                Home
            </a>

        </div>

    </div>

</div>

</body>
</html>