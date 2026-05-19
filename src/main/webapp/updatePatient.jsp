<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.medicalsystem.model.Patient" %>
<%@ page import="com.medicalsystem.service.PatientService" %>
<html>
<head>
    <title>Update Patient - Medical System</title>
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
            <div class="card shadow border-0">
                <div class="card-header bg-warning text-dark text-center p-3">
                    <h3 class="mb-0"><i class="fas fa-user-edit"></i> Update Patient Details</h3>
                </div>
                <div class="card-body p-4">

                    <%
                        // Get the ID from the URL and fetch the specific patient's details
                        String patientId = request.getParameter("id");
                        PatientService ps = new PatientService();
                        Patient patient = ps.getPatientById(patientId);

                        if (patient != null) {
                    %>

                    <form action="updatePatientServlet" method="post">
                        <input type="hidden" name="patientId" value="<%= patient.getId() %>">

                        <div class="mb-3">
                            <label class="form-label fw-bold">Patient ID (Cannot be changed)</label>
                            <input type="text" class="form-control" value="<%= patient.getId() %>" disabled>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Full Name</label>
                            <input type="text" name="fullName" class="form-control" value="<%= patient.getName() %>" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Email Address</label>
                            <input type="email" name="email" class="form-control" value="<%= patient.getEmail() %>" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Password</label>
                            <input type="password" name="password" class="form-control" value="<%= patient.getPassword() %>" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Phone Number</label>
                            <input type="text" name="phone" class="form-control" value="<%= patient.getPhoneNumber() %>" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Address</label>
                            <input type="text" name="address" class="form-control" value="<%= patient.getAddress() %>" required>
                        </div>

                        <div class="d-grid mt-4">
                            <button type="submit" class="btn btn-warning btn-lg fw-bold"><i class="fas fa-save"></i> Save Changes</button>
                        </div>
                    </form>

                    <%
                        } else {
                    %>
                        <div class="alert alert-danger text-center">
                            <i class="fas fa-exclamation-triangle"></i> Patient record not found!
                        </div>
                    <% } %>

                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>