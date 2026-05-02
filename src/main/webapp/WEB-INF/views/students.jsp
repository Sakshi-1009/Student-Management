<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Students</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/includes/header.jspf" %>

<main>
    <div class="card">
        <div class="actions">
            <a class="btn btn-primary" href="${pageContext.request.contextPath}/students/new">Add student</a>
            <a class="btn btn-ghost" href="${pageContext.request.contextPath}/">Home</a>
        </div>
        <h1>Students</h1>
        <p class="subtitle">Loaded from the service layer and bound with JSTL/EL.</p>

        <c:if test="${not empty success}">
            <div class="flash success"><c:out value="${success}"/></div>
        </c:if>

        <c:choose>
            <c:when test="${empty students}">
                <p class="empty">No students yet.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Major</th>
                        <th></th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="s" items="${students}">
                        <tr>
                            <td>${s.id}</td>
                            <td><c:out value="${s.name}"/></td>
                            <td><c:out value="${s.email}"/></td>
                            <td><c:out value="${s.major}"/></td>
                            <td><a href="${pageContext.request.contextPath}/students/${s.id}/edit">Edit</a></td>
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
