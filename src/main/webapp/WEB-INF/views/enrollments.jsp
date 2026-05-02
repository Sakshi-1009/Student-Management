<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Enrollments (inner join)</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/includes/header.jspf" %>

<main>
    <div class="card">
        <div class="actions">
            <a class="btn btn-ghost" href="${pageContext.request.contextPath}/">Home</a>
        </div>
        <h1>Student–course enrollments</h1>
        <p class="subtitle">Rows produced by <code>EnrollmentRepository.findAllStudentCoursesInnerJoin()</code> (JPQL <code>JOIN</code>).</p>

        <c:choose>
            <c:when test="${empty rows}">
                <p class="empty">No enrollment rows (inner join would be empty).</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                    <tr>
                        <th>Student</th>
                        <th>Email</th>
                        <th>Course</th>
                        <th>Title</th>
                        <th>Credits</th>
                        <th>Grade</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="r" items="${rows}">
                        <tr>
                            <td><c:out value="${r.studentName}"/></td>
                            <td><c:out value="${r.studentEmail}"/></td>
                            <td><c:out value="${r.courseCode}"/></td>
                            <td><c:out value="${r.courseTitle}"/></td>
                            <td>${r.credits}</td>
                            <td><c:out value="${r.grade}"/></td>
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
