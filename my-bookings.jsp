<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="common/header.jsp" %>

<h2>My Bookings</h2>
<a href="${pageContext.request.contextPath}/user/dashboard">Back to Dashboard</a>
<br><br>

<c:if test="${not empty successMessage}">
    <p class="success">${successMessage}</p>
</c:if>
<c:if test="${not empty errorMessage}">
    <p class="error">${errorMessage}</p>
</c:if>

<c:if test="${empty bookings}">
    <p>You have no bookings yet.</p>
</c:if>

<c:if test="${not empty bookings}">
    <div style="overflow-x: auto;">
    <table>
        <tr>
            <th>Booking ID</th>
            <th>Flight Number</th>
            <th>Journey Date</th>
            <th>Passengers</th>
            <th>Total Price</th>
            <th>Status</th>
            <th>Action</th>
            <th>Cancel</th>
        </tr>
        <c:forEach var="b" items="${bookings}">
            <tr>
                <td>${b.bookingId}</td>
                <td>${b.flightNumber}</td>
                <td>${b.journeyDate}</td>
                <td>${b.seats}</td>
                <td>Rs. ${b.totalPrice}</td>
                <td>${b.status}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/user/bookings/${b.bookingId}/tickets"
                       class="btn">View Tickets</a>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${b.cancellable}">
                            <form action="${pageContext.request.contextPath}/user/bookings/${b.bookingId}/cancel"
                                  method="post" style="display: inline;"
                                  onsubmit="return confirm('Cancel this whole booking?');">
                                <button type="submit" class="btn" style="background: #dc3545;">Cancel</button>
                            </form>
                        </c:when>
                        <c:otherwise>
                            <button class="btn" style="background: #999;" disabled>Cancel</button>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
    </table>
    </div>
</c:if>

<%@ include file="common/footer.jsp" %>