<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>School Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/includes/header.jspf" %>

<main>
    <div class="card">
        <h1>Students &amp; courses management</h1>
        <p class="subtitle">Create, list, and update students and courses; view enrollments using a repository inner join.</p>

        <c:if test="${not empty success}">
            <div class="flash success"><c:out value="${success}"/></div>
        </c:if>
        <c:if test="${not empty error}">
            <div class="flash error"><c:out value="${error}"/></div>
        </c:if>

        <div class="grid-tiles">
            <div class="tile">
                <h2>Students</h2>
                <p>Browse roster or add records with validated forms.</p>
                <div class="actions">
                    <a class="btn btn-primary" href="${pageContext.request.contextPath}/students">List students</a>
                    <a class="btn btn-ghost" href="${pageContext.request.contextPath}/students/new">Add student</a>
                </div>
            </div>
            <div class="tile">
                <h2>Courses</h2>
                <p>Maintain catalog codes, titles, and credit hours.</p>
                <div class="actions">
                    <a class="btn btn-primary" href="${pageContext.request.contextPath}/courses">List courses</a>
                    <a class="btn btn-ghost" href="${pageContext.request.contextPath}/courses/new">Add course</a>
                </div>
            </div>
            <div class="tile">
                <h2>Inner join report</h2>
                <p>Enrollment rows projecting student + course columns from one JPQL query.</p>
                <div class="actions">
                    <a class="btn btn-primary" href="${pageContext.request.contextPath}/enrollments">Open report</a>
                </div>
            </div>
        </div>
    </div>
</main>
</body>
</html>
