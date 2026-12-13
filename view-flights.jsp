<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="common/header.jsp" %>

<h2>Flight Journey Status</h2>
<p>Current Date: ${today}</p>

<!-- Tabs -->
<a href="?tab=upcoming"  class="btn">Upcoming Journeys (${upcoming.size()})</a>
<a href="?tab=completed" class="btn">Completed Journeys (${completed.size()})</a>
<a href="${pageContext.request.contextPath}/admin/dashboard" style="margin-left: 15px;">Back to Dashboard</a>

<!-- Pick the right list for the chosen tab -->
<c:set var="journeys" value="${tab == 'completed' ? completed : upcoming}"/>

<h3>${tab == 'completed' ? 'Completed Journeys' : 'Upcoming Journeys'}</h3>

<c:if test="${empty journeys}">
    <p>No journeys to show.</p>
</c:if>

<c:if test="${not empty journeys}">
    <table>
        <tr>
            <th>Flight Number</th>
            <th>Route</th>
            <th>Journey Date</th>
            <th>Total Passengers</th>
            <th>Total Bookings</th>
            <th>Total Revenue</th>
            <th>Days Until Journey</th>
        </tr>
        <c:forEach var="j" items="${journeys}">
            <tr>
                <td>${j.flightNumber}</td>
                <td>${j.source} to ${j.destination}</td>
                <td>${j.journeyDate}</td>
                <td>${j.totalPassengers}</td>
                <td>${j.totalBookings}</td>
                <td>Rs. ${j.totalRevenue}</td>
                <td>
                    <c:choose>
                        <c:when test="${tab == 'completed'}">Completed</c:when>
                        <c:otherwise>${j.daysUntilJourney} days</c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
    </table>
</c:if>

<%@ include file="common/footer.jsp" %>