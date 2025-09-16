<%--<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>--%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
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
    <title>questionList</title>
</head>
<body>
<h3>Danh sach cau hoi</h3>
<h2>Bai thi : ${exam.title}</h2>
<a href="<%=request.getContextPath()%>/question/add?examId=${exam.id}">Them cau hoi</a>
<table border="1px">
    <thead>
    <tr>
        <th>Id</th>
        <th>Noi dung</th>
        <th>Hanh dong</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${listQuestions}" var="question">
        <tr>
            <td>${question.id}</td>
            <td>${question.content}</td>
            <td><a href="<%=request.getContextPath()%>/answer/findall?questionId=${question.id}">Xem chi tiet</a></td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
