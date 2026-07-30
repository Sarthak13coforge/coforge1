<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Account</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">


</head>
<body class="bg-light">

<div class="container mt-5">

    <div class="row justify-content-center">

        <div class="col-md-6">

            <div class="card shadow">

                <div class="card-header bg-primary text-white">
                    <h3 class="text-center">Add New Account</h3>
                </div>

                <div class="card-body">

                    <form action="create" method="post">

                        <div class="mb-3">
                            <label class="form-label">Account Number</label>
                            <input type="number"
                                   class="form-control"
                                   name="accNo"
                                   placeholder="Enter Account Number"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Bank Name</label>
                            <input type="text"
                                   class="form-control"
                                   name="bankName"
                                   placeholder="Enter Bank Name"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Address</label>
                            <textarea class="form-control"
                                      name="address"
                                      rows="3"
                                      placeholder="Enter Address"
                                      required></textarea>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Balance</label>
                            <input type="number"
                                   step="0.01"
                                   class="form-control"
                                   name="balance"
                                   placeholder="Enter Balance"
                                   required>
                        </div>

                        <div class="d-grid">
                            <button type="submit" class="btn btn-success">
                                Save Account
                            </button>
                        </div>

                        <div class="d-grid mt-2">
                            <button type="reset" class="btn btn-secondary">
                                Reset
                            </button>
                        </div>

                    </form>

                </div>

            </div>

        </div>

    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>