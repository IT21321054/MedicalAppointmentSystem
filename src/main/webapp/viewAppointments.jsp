<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.medicalsystem.model.Appointment" %>
<html>
<head>
    <title>Manage Appointments - Medical System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        .table-container { margin-top: 50px; }
        .card-header { background-color: #0dcaf0; color: #000; font-weight: bold; } /* Cyan theme for appointments */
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
            <h3 class="mb-0">All Booked Appointments</h3>
            <a href="bookAppointment.jsp" class="btn btn-dark btn-sm">Book New Appointment</a>
        </div>
        <div class="card-body">
            <table class="table table-hover table-bordered border">
                <thead class="table-dark">
                    <tr>
                        <th>Appointment ID</th>
                        <th>Patient ID</th>
                        <th>Doctor ID</th>
                        <th>Date</th>
                        <th>Time</th>
                        <th>Status</th>
                        <th class="text-center">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        List<Appointment> appointments = (List<Appointment>) request.getAttribute("appointmentList");
                        if (appointments != null && !appointments.isEmpty()) {
                            for (Appointment app : appointments) {
                    %>
                    <tr>
                        <td class="fw-bold text-primary"><%= app.getAppointmentId() %></td>
                        <td><%= app.getPatientId() %></td>
                        <td><%= app.getDoctorId() %></td>
                        <td><%= app.getDate() %></td>
                        <td><%= app.getTime() %></td>
                        <td>
                            <span class="badge bg-warning text-dark"><%= app.getStatus() %></span>
                        </td>
                        <td class="text-center">
                            <a href="cancelAppointment?id=<%= app.getAppointmentId() %>"
                               class="btn btn-danger btn-sm"
                               onclick="return confirm('Are you sure you want to cancel this appointment?')">
                               Cancel Appointment
                            </a>
                        </td>
                    </tr>
                    <%
                            }
                        } else {
                    %>
                    <tr>
                        <td colspan="7" class="text-center text-muted py-4">
                            No appointments found.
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