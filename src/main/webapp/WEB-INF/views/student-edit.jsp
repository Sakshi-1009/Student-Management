<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Edit student</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/includes/header.jspf" %>

<main>
    <div class="card">
        <div class="actions">
            <a class="btn btn-ghost" href="${pageContext.request.contextPath}/students">Back</a>
        </div>
        <h1>Edit student</h1>
        <p class="subtitle">Update flows through StudentService.update into the StudentRepository.</p>

        <form:form cssClass="form-grid" method="post" modelAttribute="studentForm"
                   action="${pageContext.request.contextPath}/students/${studentForm.id}">
            <form:hidden path="id"/>
            <div>
                <label for="name">Full name</label>
                <form:input id="name" path="name" type="text"/>
                <form:errors path="name" cssClass="error" element="div"/>
            </div>
            <div>
                <label for="email">Campus email</label>
                <form:input id="email" path="email" type="email"/>
                <form:errors path="email" cssClass="error" element="div"/>
            </div>
            <div>
                <label for="major">Major (optional)</label>
                <form:input id="major" path="major" type="text"/>
                <form:errors path="major" cssClass="error" element="div"/>
            </div>
            <button class="btn btn-primary" type="submit">Save changes</button>
        </form:form>
    </div>
</main>
</body>
</html>
