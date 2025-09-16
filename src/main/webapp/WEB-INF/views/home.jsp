<%--<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>--%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 16/09/2025
  Time: 11:13 SA
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>home</title>
</head>
<body>
<h1 style="text-align: center">Danh sach bai thi</h1>
<form method="get" action="<%=request.getContextPath()%>/home" style="margin-left: 60px">
    <input name="search" id="search" value="${search}" style="width: 300px ; height: 40px"/>
    <input type="submit" value="search">
</form>

<div style="display: flex ; margin-left: 80px ; padding: 20px ; gap: 20px ">
    <c:forEach items="${listExam}" var="exam">
        <div style="border: 1px black solid ; padding: 20px">
            <h4 style="  color: #007BFF;">${exam.title}</h4>
            <p>${exam.description}</p>
            <a href="">Play</a>
        </div>
    </c:forEach>
</div>


<c:forEach items="${totalPage}" var="p">
    <button>
        <a href="<%=request.getContextPath()%>/home?page=${p-1}&search=${search}">${p}</a>
    </button>
</c:forEach>
</body>
</html>
