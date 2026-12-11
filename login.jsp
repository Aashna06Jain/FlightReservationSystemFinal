<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="common/header.jsp" %>

<div class="form-box">
    <h3>Login</h3>

    <!-- Green message after a successful sign up -->
    <c:if test="${not empty successMessage}">
        <p class="success">${successMessage}</p>
    </c:if>

    <!-- Red message for wrong email or password -->
    <c:if test="${not empty errorMessage}">
        <p class="error">${errorMessage}</p>
    </c:if>

    <form:form action="login" method="post" modelAttribute="loginForm">

        Email
        <form:input path="email" placeholder="Enter your email"/>
        <form:errors path="email" cssClass="error"/>
        <br><br>

        Password
        <form:password path="password" placeholder="Enter your password"/>
        <form:errors path="password" cssClass="error"/>
        <br><br>

        <button type="submit" class="btn">Login</button>
    </form:form>

    <p>Don't have an account? <a href="signup">Sign up here</a></p>
</div>

<%@ include file="common/footer.jsp" %>