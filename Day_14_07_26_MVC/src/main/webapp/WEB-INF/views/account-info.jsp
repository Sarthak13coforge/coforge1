<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Account Details</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">


</head>
<body>

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-info text-white">
            <h3 class="text-center">Account Details</h3>
        </div>

        <div class="card-body">

            <table class="table table-bordered">

                <tr>
                    <th width="30%">Account Number</th>
                    <td>${account.accNo}</td>
                </tr>

                <tr>
                    <th>Bank Name</th>
                    <td>${account.bankName}</td>
                </tr>

                <tr>
                    <th>Address</th>
                    <td>${account.address}</td>
                </tr>

                <tr>
                    <th>Balance</th>
                    <td>${account.balance}</td>
                </tr>

            </table>

            <a href="${pageContext.request.contextPath}/account"
               class="btn btn-secondary">
               Back
            </a>

        </div>

    </div>

</div>

</body>
</html>