<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Medicare - Medical Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

    <style>
        body { background-color: #f4f7f6; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }

        /* Modern Hero Section */
        .hero-section {
            background: linear-gradient(135deg, #0052D4, #4364F7, #6FB1FC);
            color: white;
            padding: 80px 0 60px;
            text-align: center;
            border-bottom-left-radius: 50px;
            border-bottom-right-radius: 50px;
            box-shadow: 0 10px 30px rgba(0, 82, 212, 0.2);
            margin-bottom: 50px;
        }

        /* Card Styling & Hover Effects */
        .module-card {
            border: none;
            border-radius: 15px;
            transition: all 0.3s ease;
            background: white;
            padding: 30px 20px;
            height: 100%;
        }
        .module-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 15px 30px rgba(0,0,0,0.1) !important;
        }

        /* Circular Icon Wrapper */
        .icon-wrapper {
            width: 80px;
            height: 80px;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0 auto 20px;
            font-size: 2.5rem;
            color: white;
            box-shadow: 0 5px 15px rgba(0,0,0,0.2);
        }

        /* Specific Colors for Modules */
        .bg-patient { background-color: #00c6ff; }
        .bg-doctor { background-color: #28a745; }
        .bg-appointment { background-color: #fd7e14; }
        .bg-billing { background-color: #6f42c1; }
        .bg-admin { background-color: #dc3545; }

        a { text-decoration: none; color: inherit; }
    </style>
</head>
<body>

    <div class="hero-section">
        <div class="container">
            <h1 class="display-4 fw-bold mb-3"><i class="fas fa-heartbeat fa-pulse"></i> Medicare Center</h1>
            <p class="lead fs-4">Comprehensive Healthcare Management System</p>
            <p class="opacity-75">Welcome! Please select a module to continue.</p>
        </div>
    </div>

    <div class="container pb-5">
        <div class="row g-4 text-center justify-content-center">

            <div class="col-lg-4 col-md-6">
                <a href="register.jsp">
                    <div class="card module-card shadow-sm">
                        <div class="icon-wrapper bg-patient"><i class="fas fa-procedures"></i></div>
                        <h4 class="fw-bold text-dark">Patient Portal</h4>
                        <p class="text-muted">Register new patients and view existing patient records.</p>
                        <span class="btn btn-outline-info mt-auto fw-bold">Enter Module</span>
                    </div>
                </a>
            </div>

            <div class="col-lg-4 col-md-6">
                <a href="addDoctor.jsp">
                    <div class="card module-card shadow-sm">
                        <div class="icon-wrapper bg-doctor"><i class="fas fa-user-md"></i></div>
                        <h4 class="fw-bold text-dark">Doctor Portal</h4>
                        <p class="text-muted">Onboard new doctors and manage specializations & fees.</p>
                        <span class="btn btn-outline-success mt-auto fw-bold">Enter Module</span>
                    </div>
                </a>
            </div>

            <div class="col-lg-4 col-md-6">
                <a href="bookAppointment.jsp">
                    <div class="card module-card shadow-sm">
                        <div class="icon-wrapper bg-appointment"><i class="fas fa-calendar-check"></i></div>
                        <h4 class="fw-bold text-dark">Appointments</h4>
                        <p class="text-muted">Schedule, view, and cancel medical appointments easily.</p>
                        <span class="btn btn-outline-warning mt-auto fw-bold">Enter Module</span>
                    </div>
                </a>
            </div>

            <div class="col-lg-4 col-md-6">
                <a href="checkout.jsp">
                    <div class="card module-card shadow-sm">
                        <div class="icon-wrapper bg-billing"><i class="fas fa-file-invoice-dollar"></i></div>
                        <h4 class="fw-bold text-dark">Billing & Payments</h4>
                        <p class="text-muted">Process cash/card payments and manage billing history.</p>
                        <span class="btn btn-outline-primary mt-auto fw-bold">Enter Module</span>
                    </div>
                </a>
            </div>

            <div class="col-lg-4 col-md-6">
                <a href="adminDashboard">
                    <div class="card module-card shadow-sm border border-danger">
                        <div class="icon-wrapper bg-admin"><i class="fas fa-cogs"></i></div>
                        <h4 class="fw-bold text-danger">System Admin</h4>
                        <p class="text-muted">Access high-level analytics, statistics, and full system control.</p>
                        <span class="btn btn-danger mt-auto fw-bold">Admin Login</span>
                    </div>
                </a>
            </div>

        </div>
    </div>

    <footer class="text-center py-4 mt-5 text-muted">
        <p class="mb-0">&copy; 2024 Medicare Appointment System. All Rights Reserved.</p>
        <small>Developed for Object Oriented Programming Project</small>
    </footer>

</body>
</html>