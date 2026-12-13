<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="common/header.jsp" %>

<h2>Admin Dashboard</h2>
<p>Welcome, ${sessionScope.loggedInUser.email}</p>

<h3>Flight Management</h3>

<div class="box" style="text-align: center; border: 1px solid #ccc; padding: 20px;">
    <h3>Add New Flight</h3>
    <p>Create new flight routes and schedules.</p>
    <a href="${pageContext.request.contextPath}/admin/flights/add" class="btn">Add Flight</a>
</div>

<div class="box" style="text-align: center; border: 1px solid #ccc; padding: 20px;">
    <h3>View Flights</h3>
    <p>See upcoming and completed journeys.</p>
    <a href="${pageContext.request.contextPath}/admin/flights" class="btn">View Flights</a>
</div>

<%@ include file="common/footer.jsp" %>