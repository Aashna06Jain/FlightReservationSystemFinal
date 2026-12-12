<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="common/header.jsp" %>

<div class="form-box">
    <h3>Add Passenger ${passengerNumber}</h3>
    <p>Passenger ${passengerNumber} of ${totalPassengers}</p>

    <form:form action="${pageContext.request.contextPath}/booking/passenger"
               method="post" modelAttribute="passengerForm">

        Passenger Name *
        <form:input path="passengerName" placeholder="Enter full name"/>
        <form:errors path="passengerName" cssClass="error"/>
        <br><br>

        Age *
        <form:input path="age" type="number" min="1" max="120"/>
        <form:errors path="age" cssClass="error"/>
        <br><br>

        Gender *
        <form:select path="gender">
            <form:option value="" label="Select Gender"/>
            <form:option value="Male" label="Male"/>
            <form:option value="Female" label="Female"/>
            <form:option value="Other" label="Other"/>
        </form:select>
        <form:errors path="gender" cssClass="error"/>
        <br><br>

        <!-- Last passenger: "Complete Booking". Others: "Continue" -->
        <c:choose>
            <c:when test="${passengerNumber == totalPassengers}">
                <button type="submit" class="btn">Complete Booking</button>
            </c:when>
            <c:otherwise>
                <button type="submit" class="btn">Add Passenger &amp; Continue</button>
            </c:otherwise>
        </c:choose>
    </form:form>
</div>

<%@ include file="common/footer.jsp" %>