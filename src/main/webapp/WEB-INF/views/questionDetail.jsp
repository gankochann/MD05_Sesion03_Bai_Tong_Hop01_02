<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
    <title>questionDetail</title>
</head>
<body>
<h2>Chi tiet cau hoi</h2>
<h3>${question.content}</h3>
<h4>Noi dung : ${question.content}</h4>
<h5>Danh sach dap an</h5>
<c:forEach items="${listAnswer}" var="answer">
    <p>${answer.content}</p>
</c:forEach>

<a href="<%=request.getContextPath()%>/answer/add?questionId=${question.id}">Them dap an</a>

</body>
</html>
