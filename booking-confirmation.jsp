<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="common/header.jsp" %>

<div class="form-box" style="text-align: center;">
    <h2 class="success">Booking Confirmed!</h2>
    <p>Congratulations! Your flight is booked!</p>

    <h3>Booking ID: ${booking.bookingId}</h3>

    <p>
        <b>Flight:</b> ${flight.flightNumber} (${flight.source} to ${flight.destination})<br>
        <b>Journey Date:</b> ${booking.journeyDate}<br>
        <b>Passengers:</b> ${booking.seats}<br>
        <b>Total Price:</b> Rs. ${booking.totalPrice}
    </p>

    <p>Please save your Booking ID for future reference.</p>

    <a href="${pageContext.request.contextPath}/user/dashboard" class="btn">Go to Dashboard</a>
    <a href="javascript:window.print()" class="btn">Print Confirmation</a>
</div>

<%@ include file="common/footer.jsp" %>