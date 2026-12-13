<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="common/header.jsp" %>

<h2>My Tickets</h2>
<p>
    Booking ID: <b>${booking.bookingId}</b> |
    Flight: <b>${flight.flightNumber}</b> (${flight.source} to ${flight.destination}) |
    Status: <b>${booking.status}</b>
</p>
<a href="${pageContext.request.contextPath}/user/bookings">Back to My Bookings</a>
<br><br>

<c:if test="${not empty successMessage}">
    <p class="success">${successMessage}</p>
</c:if>
<c:if test="${not empty errorMessage}">
    <p class="error">${errorMessage}</p>
</c:if>

<!-- One card per ticket -->
<c:forEach var="t" items="${tickets}">
    <div style="display: inline-block; vertical-align: top; width: 280px;
                margin: 10px; padding: 15px; border: 1px solid #ccc;">

        <h3 style="background: #0d6efd; color: white; padding: 8px; margin-top: 0;">
            Flight Ticket
        </h3>

        <p><b>Passenger:</b> ${t.passengerName}</p>
        <p><b>Gender:</b> ${t.gender} &nbsp; <b>Age:</b> ${t.age} years</p>
        <p><b>Journey Date:</b> ${t.journeyDate}</p>
        <p><b>Seat Number:</b> ${t.seatNo}</p>
        <p><b>PNR:</b> ${t.pnrNo}</p>
        <p><b>Status:</b> ${t.status}</p>

        <c:choose>
            <c:when test="${t.cancellable}">
                <form action="${pageContext.request.contextPath}/user/bookings/tickets/${t.pnrNo}/cancel"
                      method="post" onsubmit="return confirm('Cancel this ticket?');">
                    <button type="submit" class="btn" style="background: #dc3545;">Cancel Ticket</button>
                </form>
            </c:when>
            <c:otherwise>
                <button class="btn" style="background: #999;" disabled>Cancel Ticket</button>
            </c:otherwise>
        </c:choose>
    </div>
</c:forEach>

<%@ include file="common/footer.jsp" %>