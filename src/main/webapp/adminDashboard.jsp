<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Admin Dashboard - Medical System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        .dashboard-header { background-color: #343a40; color: white; padding: 20px 0; }
        .stat-card { border-radius: 10px; color: white; }
        .bg-patients { background-color: #007bff; }
        .bg-doctors { background-color: #28a745; }
        .bg-appointments { background-color: #17a2b8; }
        .bg-revenue { background-color: #ffc107; color: #333 !important; }
        .quick-links a { text-decoration: none; color: #333; font-weight: bold; }
        .quick-links a:hover { color: #007bff; }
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

<div class="dashboard-header text-center mb-5 shadow-sm">
    <h2><i class="fas fa-hospital-user"></i> Medical Appointment System</h2>
    <p class="mb-0">System Administrator Dashboard</p>
</div>

<div class="container">
    <div class="row text-center mb-5">
        <div class="col-md-3">
            <div class="card stat-card bg-patients shadow p-4">
                <i class="fas fa-users fa-3x mb-3"></i>
                <h3><%= request.getAttribute("totalPatients") != null ? request.getAttribute("totalPatients") : "0" %></h3>
                <h5>Total Patients</h5>
            </div>
        </div>
        <div class="col-md-3">
            <div class="card stat-card bg-doctors shadow p-4">
                <i class="fas fa-user-md fa-3x mb-3"></i>
                <h3><%= request.getAttribute("totalDoctors") != null ? request.getAttribute("totalDoctors") : "0" %></h3>
                <h5>Total Doctors</h5>
            </div>
        </div>
        <div class="col-md-3">
            <div class="card stat-card bg-appointments shadow p-4">
                <i class="fas fa-calendar-check fa-3x mb-3"></i>
                <h3><%= request.getAttribute("totalAppointments") != null ? request.getAttribute("totalAppointments") : "0" %></h3>
                <h5>Appointments</h5>
            </div>
        </div>
        <div class="col-md-3">
            <div class="card stat-card bg-revenue shadow p-4">
                <i class="fas fa-file-invoice-dollar fa-3x mb-3 text-dark"></i>
                <h3>Rs. <%= request.getAttribute("totalRevenue") != null ? String.format("%.2f", request.getAttribute("totalRevenue")) : "0.00" %></h3>
                <h5 class="text-dark">Total Revenue</h5>
            </div>
        </div>
    </div>

    <div class="row">
        <div class="col-md-12">
            <div class="card shadow-sm">
                <div class="card-header bg-dark text-white">
                    <h4 class="mb-0">Quick Management Links</h4>
                </div>
                <div class="card-body quick-links">
                    <div class="row text-center">
                        <div class="col-md-3 mb-3">
                            <a href="viewPatients" class="btn btn-outline-primary w-100 py-3">
                                <i class="fas fa-users-cog d-block fa-2x mb-2"></i> Manage Patients
                            </a>
                        </div>
                        <div class="col-md-3 mb-3">
                            <a href="viewDoctors" class="btn btn-outline-success w-100 py-3">
                                <i class="fas fa-user-md d-block fa-2x mb-2"></i> Manage Doctors
                            </a>
                        </div>
                        <div class="col-md-3 mb-3">
                            <a href="viewAppointments" class="btn btn-outline-info w-100 py-3">
                                <i class="fas fa-calendar-alt d-block fa-2x mb-2"></i> View Appointments
                            </a>
                        </div>
                        <div class="col-md-3 mb-3">
                            <a href="viewBillingHistory" class="btn btn-outline-warning w-100 py-3">
                                <i class="fas fa-receipt d-block fa-2x mb-2"></i> Billing History
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>