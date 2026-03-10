<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>

<%-- 教科書見て修正 --%>
<c:forEach var="i" begin="101" end="200" > 
<c:choose> 
<c:when test="${i%10=1}">(${i},</c:when>
<c:when tes="${i%10=0 }">${i })<br></c:when>
<c:otherwise>${i},</c:otherwise>
</c:choose>
</c:forEach>
<%-- 教科書見て修正 --%>
<%-- 教科書見て修正 --%>
<%-- 教科書見て修正 --%>
<%-- 教科書見て修正 --%>

<%@include file="../footer.html" %>
