<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Patient Registration</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body class="bg-light">

<nav class="navbar navbar-expand-lg navbar-dark bg-primary shadow-sm mb-5">
    <div class="container">
        <a class="navbar-brand fw-bold fs-4" href="index.jsp">
            <i class="fas fa-heartbeat text-white"></i> Medicare Center
        </a>

        <div class="d-flex">
            <a href="index.jsp" class="btn btn-light btn-sm fw-bold shadow-sm">
                <i class="fas fa-home"></i> Back to Home
            </a>
        </div>
    </div>
</nav>

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow">
                <div class="card-header bg-primary text-white text-center">
                    <h3>Medical System - Patient Registration</h3>
                </div>
                <div class="card-body p-4">

                    <%-- Display success/error messages --%>
                    <% String status = request.getParameter("status"); %>
                    <% if("success".equals(status)) { %>
                        <div class="alert alert-success">Registration Successful! Data saved to file.</div>
                    <% } else if("error".equals(status)) { %>
                        <div class="alert alert-danger">Error saving data. Please try again.</div>
                    <% } %>

                    <form action="registerPatient" method="post">
                        <div class="mb-3">
                            <label class="form-label">Patient ID</label>
                            <input type="text" name="patientId" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Full Name</label>
                            <input type="text" name="fullName" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Email Address</label>
                            <input type="email" name="email" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Password</label>
                            <input type="password" name="password" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Phone Number</label>
                            <input type="text" name="phone" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Address</label>
                            <textarea name="address" class="form-control" rows="2" required></textarea>
                        </div>
                        <button type="submit" class="btn btn-primary w-100">Register Patient</button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>