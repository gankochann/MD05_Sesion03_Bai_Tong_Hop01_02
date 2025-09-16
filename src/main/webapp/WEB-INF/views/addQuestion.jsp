<%--<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>--%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 15/09/2025
  Time: 8:41 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>addQuestion</title>
</head>
<body>
<h3>Form Add Question</h3>
<form:form modelAttribute="questionDto" method="post" action="/question/add?examId=${exam.id}">
    <form:label path="content">Content</form:label>
    <form:input path="content"/>
    <form:errors path="content"/><br>

    <input type="submit" value="Create,,,">
</form:form>
</body>
</html>
