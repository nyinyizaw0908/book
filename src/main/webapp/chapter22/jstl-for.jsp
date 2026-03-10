<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>


<%-- 教科書見て修正 --%>
<c:forEach var="i" begin="1" end="9" > 
<%-- 教科書見て修正 --%>
${i }<br>
<%-- 教科書見て修正 --%>
</c:forEach>

<%@include file="../footer.html" %>
