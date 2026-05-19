<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.medicalsystem.model.Doctor" %>
<html>
<head>
    <title>Registered Doctors - Medical System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        .table-container { margin-top: 50px; }
        /* Using a green theme to match your registration form */
        .card-header { background-color: #198754; color: white; }
    </style>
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

<div class="container table-container">
    <div class="card shadow border-0">
        <div class="card-header d-flex justify-content-between align-items-center p-3">
            <h3 class="mb-0">Registered Doctors List</h3>
            <a href="addDoctor.jsp" class="btn btn-light btn-sm fw-bold text-success">Add New Doctor</a>
        </div>
        <div class="card-body">
            <table class="table table-hover table-striped border">
                <thead class="table-dark">
                    <tr>
                        <th>Doctor ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Specialization</th>
                        <th>Fee (Rs.)</th>
                        <th class="text-center">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <%-- Logic to iterate over the doctorList provided by the Servlet --%>
                    <%
                        List<Doctor> doctors = (List<Doctor>) request.getAttribute("doctorList");
                        if (doctors != null && !doctors.isEmpty()) {
                            for (Doctor d : doctors) {
                    %>
                    <tr>
                        <td><%= d.getId() %></td>
                        <td>Dr. <%= d.getName() %></td>
                        <td><%= d.getEmail() %></td>
                        <td>
                            <span class="badge bg-info text-dark"><%= d.getSpecialization() %></span>
                        </td>
                        <td><%= String.format("%.2f", d.getConsultationFee()) %></td>
                        <td class="text-center">
                            <a href="deleteDoctor?id=<%= d.getId() %>"
                               class="btn btn-danger btn-sm"
                               onclick="return confirm('Are you sure you want to delete Dr. <%= d.getName() %>?')">
                               Delete
                            </a>
                        </td>
                    </tr>
                    <%
                            }
                        } else {
                    %>
                    <tr>
                        <td colspan="6" class="text-center text-muted py-4">
                            No doctor records found in the database.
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