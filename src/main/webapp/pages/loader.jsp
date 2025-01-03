<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:import url="/pages/base/header.html" charEncoding="UTF-8"/>
<c:choose>
    <c:when test="${context=='admin'}">
        <c:import url="/pages/base/sub_header.jsp" charEncoding="UTF-8"/>
        <c:import url="/pages/admin/${page}.jsp" charEncoding="UTF-8"/>
        <c:import url="/pages/base/sub_footer.html" charEncoding="UTF-8"/>
    </c:when>
    <c:otherwise>
        <c:import url="/pages/${page}.html" charEncoding="UTF-8"/>
    </c:otherwise>
</c:choose>
<c:import url="/pages/base/footer.html" charEncoding="UTF-8"/>