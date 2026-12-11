<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="common/header.jsp" %>

<div class="form-box">
    <h3>Sign Up</h3>

    <form:form action="signup" method="post" modelAttribute="signupForm">

        Email
        <form:input path="email" placeholder="Enter your email"/>
        <form:errors path="email" cssClass="error"/>
        <br><br>

        Password
        <form:password path="password" placeholder="Enter your password"/>
        <form:errors path="password" cssClass="error"/>
        <br><br>

        Role
        <form:select path="role">
            <form:option value="" label="-- Select Role --"/>
            <form:option value="ADMIN" label="Admin"/>
            <form:option value="USER" label="User"/>
        </form:select>
        <form:errors path="role" cssClass="error"/>
        <br><br>

        <button type="submit" class="btn">Sign Up</button>
    </form:form>

    <p>Already have an account? <a href="login">Login here</a></p>
</div>

<%@ include file="common/footer.jsp" %>