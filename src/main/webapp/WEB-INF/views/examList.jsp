<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 15/09/2025
  Time: 6:27 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>examList</title>
</head>
<body>
<h3>Danh sach bai thi</h3>
<table border="1px">
    <thead>
    <tr>
        <th>ID</th>
        <th>Tieu de</th>
        <th>Mo ta</th>
        <th>Chi tiet</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${list}" var="l">
        <tr>
            <td>${l.id}</td>
            <td>${l.title}</td>
            <td>${l.description}</td>
            <td><a href="<%=request.getContextPath()%>/question/findall?examId=${l.id}">Xem chi tiet</a></td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<c:forEach items="${totalPage}" var="p">
    <button>
        <a href="<%=request.getContextPath()%>/exam?page=${p-1}">${p}</a>
    </button>
</c:forEach>
<hr>
<a href="<%=request.getContextPath()%>/exam/add">Create Exam</a>
</body>
</html>
