<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 16/09/2025
  Time: 10:11 SA
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>addAnswer</title>
</head>
<body>
<h3>Form them dap an</h3>
<form:form modelAttribute="answerDto" method="post" action="/answer/add?questionId=${question.id}">
    <form:label path="content">content</form:label>
    <form:input path="content"/>
    <form:errors path="content"/><br>

    <form:label path="isCorrect">Dap an dung?</form:label>
    <form:select path="isCorrect">
        <form:option value="true">Dung</form:option>
        <form:option value="false">Sai</form:option>
    </form:select>

    <input type="submit" value="Them">
</form:form>
</body>
</html>
