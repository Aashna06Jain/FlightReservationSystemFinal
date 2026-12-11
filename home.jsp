<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="common/header.jsp" %>

<style>
    .box       { width: 45%; float: left; margin: 20px; }
    .box input { width: 100%; padding: 8px; margin: 5px 0; }
    .error     { color: red; font-size: 13px; }
    .btn       { background: #0d6efd; color: white; padding: 8px 16px;
                 border: none; text-decoration: none; display: inline-block; }
    .results   { clear: both; margin: 20px; }
    table      { width: 100%; border-collapse: collapse; }
    th, td     { border: 1px solid #ccc; padding: 8px; text-align: left; }
</style>

<!-- LEFT BOX: Search form -->
<div class="box">
    <h3>Search Flights</h3>

    <form:form action="search" method="get" modelAttribute="searchForm">
        From
        <form:input path="source" placeholder="Enter departure city"/>
        <form:errors path="source" cssClass="error"/>
        <br><br>

        To
        <form:input path="destination" placeholder="Enter destination city"/>
        <form:errors path="destination" cssClass="error"/>
        <br><br>

        <button type="submit" class="btn">Search Flights</button>
    </form:form>
</div>

<!-- RIGHT BOX: User actions -->
<div class="box">
    <h3>User Actions</h3>
    <p>Please login to book flights and access your account.</p>
    <a href="login" class="btn">Login</a>
    <a href="signup" class="btn">Sign Up</a>
</div>

<!-- RESULTS: only shown after a search -->
<div class="results">
    <c:if test="${flights != null}">

        <h3>Available Flights</h3>

        <c:if test="${empty flights}">
            <p>No flights found for this route.</p>
        </c:if>

        <c:if test="${not empty flights}">
            <table>
                <tr>
                    <th>Flight</th><th>Route</th><th>Schedule</th><th>Price</th><th>Action</th>
                </tr>
                <c:forEach var="f" items="${flights}">
                    <tr>
                        <td>${f.flightNumber}</td>
                        <td>${f.source} to ${f.destination}</td>
                        <td>Dep: ${f.departureTime} / Arr: ${f.arrivalTime}</td>
                        <td>Rs. ${f.pricePerSeat}</td>
                        <td><a href="booking/${f.flightId}" class="btn">Book</a></td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>

    </c:if>
</div>

<%@ include file="common/footer.jsp" %>