<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">

</head>
<body>
 <h1>Update account</h1>
 <div class="container mt-5">

    <div class="card shadow">
        <div class="card-header bg-warning text-dark">
            <h3 class="text-center">Update Account</h3>
        </div>

        <div class="card-body">

            <form:form action="/Day_14_07_26_MVC/account/modify"
                       method="post"
                       modelAttribute="account">

                <div class="mb-3">
                    <label class="form-label">Account Number</label>

                    <form:input path="accNo"
                                cssClass="form-control"
                                readonly="true"/>

                </div>

                <div class="mb-3">
                    <label class="form-label">Bank Name</label>

                    <form:input path="bankName"
                                cssClass="form-control"/>

                </div>

                <div class="mb-3">
                    <label class="form-label">Address</label>

                    <form:input path="address"
                                cssClass="form-control"/>

                </div>

                <div class="mb-3">
                    <label class="form-label">Balance</label>

                    <form:input path="balance"
                                cssClass="form-control"/>

                </div>

                <button type="submit" class="btn btn-success">
                    Update Account
                </button>

                

            </form:form>

        </div>
    </div>

</div>
</body>
</html>