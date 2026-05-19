<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.medicalsystem.model.Patient" %>
<html>
<head>
    <title>Registered Patients - Medical System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        .table-container { margin-top: 50px; }
    </style>
</head>
<body class="bg-light">

<nav class="navbar navbar-expand-lg navbar-dark bg-primary shadow-sm mb-4">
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

<div class="container table-container pb-5">

    <%-- Show success or error messages after an update --%>
    <% String updateStatus = request.getParameter("update"); %>
    <% if("success".equals(updateStatus)) { %>
        <div class="alert alert-success"><i class="fas fa-check-circle"></i> Patient details updated successfully!</div>
    <% } else if("error".equals(updateStatus)) { %>
        <div class="alert alert-danger"><i class="fas fa-times-circle"></i> Error updating patient details.</div>
    <% } %>

    <div class="card shadow border-0">
        <div class="card-header bg-dark text-white d-flex justify-content-between align-items-center p-3">
            <h3 class="mb-0"><i class="fas fa-users"></i> Registered Patients List</h3>
            <a href="register.jsp" class="btn btn-primary btn-sm fw-bold shadow-sm">
                <i class="fas fa-plus"></i> Add New Patient
            </a>
        </div>
        <div class="card-body">
            <table class="table table-hover table-bordered border">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Phone</th>
                        <th>Address</th>
                        <th class="text-center">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        List<Patient> patients = (List<Patient>) request.getAttribute("patientList");
                        if (patients != null && !patients.isEmpty()) {
                            // The loop starts here, meaning 'p' is only valid inside this block
                            for (Patient p : patients) {
                    %>
                    <tr>
                        <td class="fw-bold"><%= p.getId() %></td>
                        <td><%= p.getName() %></td>
                        <td><%= p.getEmail() %></td>
                        <td><%= p.getPhoneNumber() %></td>
                        <td><%= p.getAddress() %></td>

                        <td class="text-center">

                            <a href="updatePatient.jsp?id=<%= p.getId() %>" class="btn btn-warning btn-sm shadow-sm fw-bold me-2">
                                <i class="fas fa-edit"></i> Edit
                            </a>

                            <a href="deletePatient?id=<%= p.getId() %>"
                               class="btn btn-danger btn-sm shadow-sm fw-bold"
                               onclick="return confirm('Are you sure you want to delete patient: <%= p.getName() %>?')">
                               <i class="fas fa-trash-alt"></i> Delete
                            </a>

                        </td>
                    </tr>
                    <%
                            } // End of the loop
                        } else {
                    %>
                    <tr>
                        <td colspan="6" class="text-center text-muted py-4">
                            <i class="fas fa-info-circle"></i> No patient records found.
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>

</body>
</html>