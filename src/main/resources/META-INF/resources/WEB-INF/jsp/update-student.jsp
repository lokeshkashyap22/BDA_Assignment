<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Student</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
    <div class="container">
        <h1>Update Student</h1>

        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/students/list" class="btn btn-secondary">Back to Students</a>
        </div>

        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <form:form method="post" modelAttribute="student" action="${pageContext.request.contextPath}/students/edit/${student.id}">
            <form:hidden path="id"/>
            <form:hidden path="version"/>

            <div class="form-group">
                <label for="name">Student Name:</label>
                <form:input path="name" id="name" class="form-control" required="true" />
            </div>

            <div class="form-group">
                <label for="email">Email:</label>
                <form:input path="email" id="email" type="email" class="form-control" required="true" />
            </div>

            <div class="form-group">
                <label>Enrolled Courses:</label>
                <div class="checkbox-group">
                    <c:forEach var="course" items="${courses}">
                        <div class="checkbox-item">
                            <c:set var="enrolled" value="false" />
                            <c:forEach var="studentCourse" items="${student.courses}">
                                <c:if test="${studentCourse.id == course.id}">
                                    <c:set var="enrolled" value="true" />
                                </c:if>
                            </c:forEach>
                            <input type="checkbox" name="courseIds" value="${course.id}" id="course_${course.id}"
                                   <c:if test="${enrolled}">checked</c:if>>
                            <label for="course_${course.id}">${course.title} (${course.code})</label>
                        </div>
                    </c:forEach>
                    <c:if test="${empty courses}">
                        <p class="no-data">No courses available</p>
                    </c:if>
                </div>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Update Student</button>
                <a href="${pageContext.request.contextPath}/students/list" class="btn btn-cancel">Cancel</a>
            </div>
        </form:form>
    </div>
</body>
</html>
