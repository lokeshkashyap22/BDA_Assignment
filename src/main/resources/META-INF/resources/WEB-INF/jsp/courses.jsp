<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Courses List</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
    <div class="container">
        <h1>Courses Management</h1>

        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/courses/add" class="btn btn-primary">Add New Course</a>
            <a href="${pageContext.request.contextPath}/students/list" class="btn btn-secondary">View Students</a>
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
                    <th>Course Title</th>
                    <th>Course Code</th>
                    <th>Enrolled Students</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="course" items="${courses}">
                    <tr>
                        <td>${course.id}</td>
                        <td>${course.title}</td>
                        <td>${course.code}</td>
                        <td>
                            <c:forEach var="student" items="${course.students}" varStatus="status">
                                ${student.name}<c:if test="${!status.last}">, </c:if>
                            </c:forEach>
                            <c:if test="${empty course.students}">
                                <em>No students enrolled</em>
                            </c:if>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/courses/edit/${course.id}" class="btn btn-edit">Edit</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty courses}">
                    <tr>
                        <td colspan="5" class="no-data">No courses found</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </div>
</body>
</html>
