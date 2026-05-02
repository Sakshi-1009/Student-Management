<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Edit course</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/includes/header.jspf" %>

<main>
    <div class="card">
        <div class="actions">
            <a class="btn btn-ghost" href="${pageContext.request.contextPath}/courses">Back</a>
        </div>
        <h1>Edit course</h1>
        <p class="subtitle">Updating this record flows through CourseService.update.</p>

        <form:form cssClass="form-grid" method="post" modelAttribute="courseForm"
                   action="${pageContext.request.contextPath}/courses/${courseForm.id}">
            <form:hidden path="id"/>
            <div>
                <label for="code">Course code</label>
                <form:input id="code" path="code" type="text"/>
                <form:errors path="code" cssClass="error" element="div"/>
            </div>
            <div>
                <label for="title">Title</label>
                <form:input id="title" path="title" type="text"/>
                <form:errors path="title" cssClass="error" element="div"/>
            </div>
            <div>
                <label for="credits">Credits</label>
                <form:input id="credits" path="credits" type="number" min="1" max="12"/>
                <form:errors path="credits" cssClass="error" element="div"/>
            </div>
            <button class="btn btn-primary" type="submit">Save changes</button>
        </form:form>
    </div>
</main>
</body>
</html>
