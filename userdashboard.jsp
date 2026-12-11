<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="common/header.jsp" %>

<div class="form-box">
    <h3>My Dashboard</h3>
    <p>Welcome, ${sessionScope.loggedInUser.email}</p>
    <p>(My Bookings and Search Flights come in Milestone 5)</p>
</div>

<%@ include file="common/footer.jsp" %>