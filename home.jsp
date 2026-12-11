<%@ include file="common/header.jsp" %>

<div class="container my-4">
    <div class="row">

        <!-- LEFT SIDE: Search form -->
        <div class="col-md-6">
            <h4>🔍 Search Flights</h4>

            <form:form method="get"
                       action="${pageContext.request.contextPath}/search"
                       modelAttribute="searchForm">

                <div class="mb-3">
                    <label class="form-label">From</label>
                    <form:input path="source" cssClass="form-control"
                                placeholder="Enter departure city"/>
                    <form:errors path="source" cssClass="text-danger small"/>
                </div>

                <div class="mb-3">
                    <label class="form-label">To</label>
                    <form:input path="destination" cssClass="form-control"
                                placeholder="Enter destination city"/>
                    <form:errors path="destination" cssClass="text-danger small"/>
                </div>

                <button type="submit" class="btn btn-primary">Search Flights</button>
            </form:form>
        </div>

        <!-- RIGHT SIDE: User actions -->
        <div class="col-md-6">
            <h4>👤 User Actions</h4>
            <p class="text-muted">Please login to book flights and access your account.</p>
            <a href="${pageContext.request.contextPath}/login"
               class="btn btn-primary w-100 mb-2">Login</a>
            <a href="${pageContext.request.contextPath}/signup"
               class="btn btn-outline-secondary w-100">Sign Up</a>
        </div>
    </div>

    <!-- RESULTS: only shown after a search -->
    <c:if test="${flights != null}">
        <h4 class="mt-5">✈ Available Flights</h4>

        <c:choose>
            <c:when test="${empty flights}">
                <p class="text-muted">No flights found for this route.</p>
            </c:when>

            <c:otherwise>
                <table class="table table-striped">
                    <thead>
                        <tr>
                            <th>Flight</th>
                            <th>Route</th>
                            <th>Schedule</th>
                            <th>Price</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="f" items="${flights}">
                            <tr>
                                <td>${f.flightNumber}</td>
                                <td>${f.source} → ${f.destination}</td>
                                <td>Dep: ${f.departureTime}<br>Arr: ${f.arrivalTime}</td>
                                <td>₹${f.pricePerSeat}</td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/booking/${f.flightId}"
                                       class="btn btn-sm btn-primary">Book</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </c:if>
</div>

<%@ include file="common/footer.jsp" %>