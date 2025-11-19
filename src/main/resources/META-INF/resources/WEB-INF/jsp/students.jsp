<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Students List</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
    <div class="container">
        <h1>Students Management</h1>

        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/students/add" class="btn btn-primary">Add New Student</a>
            <a href="${pageContext.request.contextPath}/courses/list" class="btn btn-secondary">View Courses</a>
        </div>

        <c:if test="${not empty success}">
            <div class="alert alert-success">${success}</div>
        </c:if>

        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <table class="table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Enrolled Courses</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="student" items="${students}">
                    <tr>
                        <td>${student.id}</td>
                        <td>${student.name}</td>
                        <td>${student.email}</td>
                        <td>
                            <c:forEach var="course" items="${student.courses}" varStatus="status">
                                ${course.title}<c:if test="${!status.last}">, </c:if>
                            </c:forEach>
                            <c:if test="${empty student.courses}">
                                <em>No courses enrolled</em>
                            </c:if>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/students/edit/${student.id}" class="btn btn-edit">Edit</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty students}">
                    <tr>
                        <td colspan="5" class="no-data">No students found</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </div>
</body>
</html>
