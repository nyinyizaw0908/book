<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>

<%-- 教科書見て修正 --%>
<jsp:useBean id = "product" class = "model.Product" scope ="request" />


<%
List<Product> list = (List<Product>)request.getAttribute("products");
for(Product p : list){
%>
    <p>
        <%= p.getId() %> :
        <%= p.getName() %> :
        <%= p.getPrice() %>
    </p>
<%

<%@include file="../footer.html" %>
