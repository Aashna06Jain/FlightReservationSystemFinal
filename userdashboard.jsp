<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="common/header.jsp" %>

<h2>My Dashboard</h2>
<p>Welcome, ${sessionScope.loggedInUser.email}</p>

<div class="box" style="text-align: center; border: 1px solid #ccc; padding: 20px;">
    <h3>My Bookings</h3>
    <p>View your tickets or cancel a booking.</p>
    <a href="${pageContext.request.contextPath}/user/bookings" class="btn">View My Bookings</a>
</div>

<div class="box" style="text-align: center; border: 1px solid #ccc; padding: 20px;">
    <h3>Search Flights</h3>
    <p>Find and book your next flight.</p>
    <a href="${pageContext.request.contextPath}/home" class="btn">Find Flights</a>
</div>

<%@ include file="common/footer.jsp" %>