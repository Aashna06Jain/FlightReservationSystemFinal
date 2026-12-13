<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="common/header.jsp" %>

<div class="form-box">
    <h3>Add Flight</h3>

    <c:if test="${not empty successMessage}">
        <p class="success">${successMessage}</p>
    </c:if>

    <form:form action="${pageContext.request.contextPath}/admin/flights/add"
               method="post" modelAttribute="flightForm">

        Flight Number *
        <form:input path="flightNumber" placeholder="e.g. AI305"/>
        <form:errors path="flightNumber" cssClass="error"/>
        <br><br>

        Source *
        <form:input path="source" placeholder="Enter source city"/>
        <form:errors path="source" cssClass="error"/>
        <br><br>

        Destination *
        <form:input path="destination" placeholder="Enter destination city"/>
        <form:errors path="destination" cssClass="error"/>
        <br><br>

        Departure Time *
        <form:input path="departureTime" type="time"/>
        <form:errors path="departureTime" cssClass="error"/>
        <br><br>

        Arrival Time *
        <form:input path="arrivalTime" type="time"/>
        <form:errors path="arrivalTime" cssClass="error"/>
        <br><br>

        Capacity *
        <form:input path="capacity" type="number" min="1"/>
        <form:errors path="capacity" cssClass="error"/>
        <br><br>

        Price per Seat (Rs.) *
        <form:input path="pricePerSeat" type="number" min="1" step="0.01"/>
        <form:errors path="pricePerSeat" cssClass="error"/>
        <br><br>

        <button type="submit" class="btn">Add Flight</button>
    </form:form>

    <br>
    <a href="${pageContext.request.contextPath}/admin/dashboard">Back to Dashboard</a>
</div>

<%@ include file="common/footer.jsp" %>