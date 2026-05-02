<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Courses</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/includes/header.jspf" %>

<main>
    <div class="card">
        <div class="actions">
            <a class="btn btn-primary" href="${pageContext.request.contextPath}/courses/new">Add course</a>
            <a class="btn btn-ghost" href="${pageContext.request.contextPath}/">Home</a>
        </div>
        <h1>Courses</h1>
        <p class="subtitle">Catalog entries with unique codes.</p>

        <c:if test="${not empty success}">
            <div class="flash success"><c:out value="${success}"/></div>
        </c:if>

        <c:choose>
            <c:when test="${empty courses}">
                <p class="empty">No courses yet.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                    <tr>
                        <th>ID</th>
                        <th>Code</th>
                        <th>Title</th>
                        <th>Credits</th>
                        <th></th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="crs" items="${courses}">
                        <tr>
                            <td>${crs.id}</td>
                            <td><c:out value="${crs.code}"/></td>
                            <td><c:out value="${crs.title}"/></td>
                            <td>${crs.credits}</td>
                            <td><a href="${pageContext.request.contextPath}/courses/${crs.id}/edit">Edit</a></td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</main>
</body>
</html>
