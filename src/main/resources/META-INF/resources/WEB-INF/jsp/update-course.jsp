<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Course</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
    <div class="container">
        <h1>Update Course</h1>

        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/courses/list" class="btn btn-secondary">Back to Courses</a>
        </div>

        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <form:form method="post" modelAttribute="course" action="${pageContext.request.contextPath}/courses/edit/${course.id}">
            <form:hidden path="id"/>

            <div class="form-group">
                <label for="title">Course Title:</label>
                <form:input path="title" id="title" class="form-control" required="true" />
            </div>

            <div class="form-group">
                <label for="code">Course Code:</label>
                <form:input path="code" id="code" class="form-control" required="true" />
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Update Course</button>
                <a href="${pageContext.request.contextPath}/courses/list" class="btn btn-cancel">Cancel</a>
            </div>
        </form:form>
    </div>
</body>
</html>
