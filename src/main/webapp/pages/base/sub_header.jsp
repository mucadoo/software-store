<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="u" scope="application" value="${sessionScope.user}"/>
<div id="container">
    <header>
        <a id="logo" href="index.jsp"></a>
        <div id="profile">
            <div id="user-data">Welcome ${u.getName()}<br />${u.getEmail()}</div>
            <div class="clearfix"></div>
            <div id="user-notifications">
                <ul>
                    <li><a href="FrontControllerServlet?action=logout" id="logout" class="logout-16 tt-top-center" title="click to log out">log out</a></li>
                </ul>
                <div class="clearfix"></div>
            </div>
            <div class="clearfix"></div>
        </div>
        <div class="clearfix"></div>
    </header>
    <div id="main">
        <div id="main-container">
