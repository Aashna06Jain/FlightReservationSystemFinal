<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="common/header.jsp" %>

<div class="form-box">
    <h3>Book Flight</h3>

    <p>
        <b>Flight Number:</b> ${flight.flightNumber}<br>
        <b>Route:</b> ${flight.source} to ${flight.destination}<br>
        <b>Price per seat:</b> Rs. ${flight.pricePerSeat}
    </p>

    <!-- Not enough seats -->
    <c:if test="${not empty errorMessage}">
        <p class="error">${errorMessage}</p>
    </c:if>

    <form:form action="${pageContext.request.contextPath}/booking/${flight.flightId}"
               method="post" modelAttribute="bookingForm">

        Journey Date *
        <form:input path="journeyDate" type="date"/>
        <form:errors path="journeyDate" cssClass="error"/>
        <br><br>

        Number of Passengers *
        <form:input path="numberOfPassengers" type="number" min="1" max="10"/>
        <form:errors path="numberOfPassengers" cssClass="error"/>
        <small>Maximum 10 passengers allowed</small>
        <br><br>

        <button type="submit" class="btn">Book Now</button>
    </form:form>

    <br>
    <a href="${pageContext.request.contextPath}/user/dashboard">Back to Dashboard</a>
</div>

<%@ include file="common/footer.jsp" %>