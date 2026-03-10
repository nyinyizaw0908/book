<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>

抽選結果：
<%-- 教科書見て修正 --%>
<c:if test = "${Math.randon()<0.5 }">
	あたり！
<%-- 教科書見て修正 --%>
</c:if>

<%@include file="../footer.html" %>
