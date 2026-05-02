<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>New student</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/includes/header.jspf" %>

<main>
    <div class="card">
        <div class="actions">
            <a class="btn btn-ghost" href="${pageContext.request.contextPath}/students">Back</a>
        </div>
        <h1>Add student</h1>
        <p class="subtitle">Submitted data passes through validated Spring MVC binding.</p>

        <form:form cssClass="form-grid" method="post" modelAttribute="studentForm"
                   action="${pageContext.request.contextPath}/students">
            <div>
                <label for="name">Full name</label>
                <form:input id="name" path="name" type="text" autocomplete="name"/>
                <form:errors path="name" cssClass="error" element="div"/>
            </div>
            <div>
                <label for="email">Campus email</label>
                <form:input id="email" path="email" type="email" autocomplete="email"/>
                <form:errors path="email" cssClass="error" element="div"/>
            </div>
            <div>
                <label for="major">Major (optional)</label>
                <form:input id="major" path="major" type="text"/>
                <form:errors path="major" cssClass="error" element="div"/>
            </div>
            <button class="btn btn-primary" type="submit">Save student</button>
        </form:form>
    </div>
</main>
</body>
</html>
