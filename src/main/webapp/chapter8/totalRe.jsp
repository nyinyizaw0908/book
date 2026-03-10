<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" errorPage="error.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%
    int price = Integer.parseInt(request.getParameter("price"));
    int count = Integer.parseInt(request.getParameter("count"));
%>

<%= price %>円 x<%= count %>個 = <%= price * count %>円

</body>
</html>