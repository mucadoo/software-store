<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="u" scope="application" value="${sessionScope.usuario}"/>
<div id="container">
    <header>
        <a id="logo" href="index.jsp"></a>
        <div id="profile">
            <div id="user-data">Bem vindo ${u.getNome()}<br />${u.getEmail()}</div>
            <div class="clearfix"></div>
            <div id="user-notifications">
                <ul>
                    <li><a href="FrontControllerServlet?action=logout" id="logout" class="logout-16 tt-top-center" title="clique para sair do sistema">sair</a></li>
                </ul>
                <div class="clearfix"></div>
            </div>
            <div class="clearfix"></div>
        </div>
        <div class="clearfix"></div>
    </header>
    <div id="main">
        <div id="main-container">