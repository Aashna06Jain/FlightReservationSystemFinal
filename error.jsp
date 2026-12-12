<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="common/header.jsp" %>

<div class="form-box" style="text-align: center;">
    <h2 class="error">Oops!</h2>
    <p>${errorMessage}</p>
    <a href="${pageContext.request.contextPath}/home" class="btn">Go to Home</a>
</div>

<%@ include file="common/footer.jsp" %>