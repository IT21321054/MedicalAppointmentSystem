<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.medicalsystem.model.Appointment" %>
<%@ page import="com.medicalsystem.service.AppointmentService" %>
<html>
<head>
    <title>Payment Checkout - Medical System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

    <script>
        // Simple JavaScript to show/hide Card Input based on selected payment method
        function toggleCardInput() {
            var method = document.getElementById("paymentMethod").value;
            var cardDiv = document.getElementById("cardInputDiv");
            var cardInput = document.getElementById("cardNumber");

            if(method === "Card") {
                cardDiv.style.display = "block";
                cardInput.required = true;
            } else {
                cardDiv.style.display = "none";
                cardInput.required = false;
                cardInput.value = ""; // clear if cash selected
            }
        }
    </script>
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

<%
    // Fetch pending appointments to show in the dropdown
    AppointmentService as = new AppointmentService();
    List<Appointment> appointments = as.getAllAppointments();
%>

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow border-0">
                <div class="card-header bg-warning text-dark text-center p-3">
                    <h3 class="mb-0 fw-bold">Payment Checkout</h3>
                </div>
                <div class="card-body p-4">

                    <% String status = request.getParameter("status"); %>
                    <% if("success".equals(status)) { %>
                        <div class="alert alert-success">
                            Payment Processed Successfully! <br>
                            <strong>Receipt No: <%= request.getParameter("payId") %></strong>
                        </div>
                    <% } else if("error".equals(status)) { %>
                        <div class="alert alert-danger">Error processing payment.</div>
                    <% } %>

                    <form action="processPayment" method="post">

                        <div class="mb-3">
                            <label class="form-label fw-bold">Select Appointment to Pay</label>
                            <select name="appointmentId" class="form-select" required>
                                <option value="" disabled selected>Choose an appointment...</option>
                                <% for(Appointment app : appointments) { %>
                                    <option value="<%= app.getAppointmentId() %>"><%= app.getAppointmentId() %> (Date: <%= app.getDate() %>)</option>
                                <% } %>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Amount (Rs.)</label>
                            <input type="number" step="0.01" name="amount" class="form-control" required placeholder="e.g. 2500.00">
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Payment Method</label>
                            <select id="paymentMethod" name="paymentMethod" class="form-select" onchange="toggleCardInput()" required>
                                <option value="" disabled selected>Select method...</option>
                                <option value="Cash">Cash (Counter)</option>
                                <option value="Card">Credit / Debit Card</option>
                            </select>
                        </div>

                        <div class="mb-3" id="cardInputDiv" style="display: none;">
                            <label class="form-label fw-bold">Card Number</label>
                            <input type="text" id="cardNumber" name="cardNumber" class="form-control" placeholder="1234 5678 9101 1121" maxlength="16">
                        </div>

                        <div class="d-grid mt-4">
                            <button type="submit" class="btn btn-warning btn-lg fw-bold">Process Payment</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>