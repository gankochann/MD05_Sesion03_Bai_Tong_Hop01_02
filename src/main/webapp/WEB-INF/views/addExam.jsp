<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 15/09/2025
  Time: 6:28 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>addExam</title>
</head>
<body>
<h3>Form Add Exam</h3>
<form:form modelAttribute="examDto" action="/exam/add" method="post">
    <form:label path="title">title</form:label>
    <form:input path="title"/>
    <form:errors path="title"/><br>

    <form:label path="description">description</form:label>
    <form:input path="description"/>
    <form:errors path="description"/><br>

    <input type="submit" value="Create...">

</form:form>
<hr>

</body>
</html>
