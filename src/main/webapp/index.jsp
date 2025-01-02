<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:choose>
    <c:when test="${sessionScope.usuario != null}">
        <c:import url="FrontControllerServlet?action=orders" charEncoding="UTF-8"/>
    </c:when>
    <c:otherwise>
        <c:import url="/pages/base/header.html" charEncoding="UTF-8"/>
        <c:import url="/pages/login.html" charEncoding="UTF-8"/>
        <c:import url="/pages/base/footer.html" charEncoding="UTF-8"/>
    </c:otherwise>
</c:choose>