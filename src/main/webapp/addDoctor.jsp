<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Doctor Registration - Medical System</title>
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
                <div class="card-header bg-success text-white text-center p-3">
                    <h3 class="mb-0"><i class="fas fa-user-md"></i> Register New Doctor</h3>
                </div>
                <div class="card-body p-4">

                    <% String status = request.getParameter("status"); %>
                    <% if("success".equals(status)) { %>
                        <div class="alert alert-success"><i class="fas fa-check-circle"></i> Doctor Registered Successfully!</div>
                    <% } else if("error".equals(status)) { %>
                        <div class="alert alert-danger"><i class="fas fa-times-circle"></i> Error saving data. Please try again.</div>
                    <% } %>

                    <form action="registerDoctor" method="post">
                        <div class="mb-3">
                            <label class="form-label fw-bold">Doctor ID</label>
                            <input type="text" name="doctorId" class="form-control" required placeholder="e.g. DOC001">
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-bold">Full Name</label>
                            <input type="text" name="fullName" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-bold">Email Address</label>
                            <input type="email" name="email" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-bold">Password</label>
                            <input type="password" name="password" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-bold">Specialization</label>
                            <select name="specialization" class="form-select" required>
                                <option value="" disabled selected>Select a specialization...</option>
                                <option value="Cardiologist">Cardiologist</option>
                                <option value="Dentist">Dentist</option>
                                <option value="Dermatologist">Dermatologist</option>
                                <option value="Neurologist">Neurologist</option>
                                <option value="General Physician">General Physician</option>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-bold">Consultation Fee (Rs.)</label>
                            <input type="number" step="0.01" name="fee" class="form-control" required placeholder="e.g. 1500.00">
                        </div>
                        <div class="d-grid mt-4">
                            <button type="submit" class="btn btn-success btn-lg fw-bold"><i class="fas fa-save"></i> Register Doctor</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>