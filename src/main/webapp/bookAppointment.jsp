<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.medicalsystem.model.Patient" %>
<%@ page import="com.medicalsystem.model.Doctor" %>
<%@ page import="com.medicalsystem.service.PatientService" %>
<%@ page import="com.medicalsystem.service.DoctorService" %>
<html>
<head>
    <title>Book Appointment - Medical System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body class="bg-light">

<%
    // Fetch active patients and doctors to populate the dropdowns
    PatientService ps = new PatientService();
    DoctorService ds = new DoctorService();
    List<Patient> patients = ps.getAllPatients();
    List<Doctor> doctors = ds.getAllDoctors();
%>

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

<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow border-0">
                <div class="card-header bg-primary text-white text-center p-3">
                    <h3 class="mb-0"><i class="fas fa-calendar-plus"></i> Book an Appointment</h3>
                </div>
                <div class="card-body p-4">

                    <%-- Alert messages --%>
                    <% String status = request.getParameter("status"); %>
                    <% if("success".equals(status)) { %>
                        <div class="alert alert-success"><i class="fas fa-check-circle"></i> Appointment Booked Successfully!</div>
                    <% } else if("error".equals(status)) { %>
                        <div class="alert alert-danger"><i class="fas fa-exclamation-triangle"></i> Booking Failed: That time slot is already taken. Please choose another time.</div>
                    <% } %>

                    <form action="bookAppointment" method="post">

                        <div class="mb-3">
                            <label class="form-label fw-bold">Select Patient</label>
                            <select name="patientId" class="form-select" required>
                                <option value="" disabled selected>Choose a patient...</option>
                                <% for(Patient p : patients) { %>
                                    <option value="<%= p.getId() %>"><%= p.getName() %> (ID: <%= p.getId() %>)</option>
                                <% } %>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Select Doctor</label>
                            <select name="doctorId" class="form-select" required>
                                <option value="" disabled selected>Choose a doctor...</option>
                                <% for(Doctor d : doctors) { %>
                                    <option value="<%= d.getId() %>">Dr. <%= d.getName() %> - <%= d.getSpecialization() %></option>
                                <% } %>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Date</label>
                            <input type="date" name="date" class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Time</label>
                            <input type="time" name="time" class="form-control" required>
                        </div>

                        <div class="d-grid mt-4">
                            <button type="submit" class="btn btn-primary btn-lg fw-bold"><i class="fas fa-calendar-check"></i> Book Appointment</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>