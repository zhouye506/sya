<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>我的订单 - 在线票务系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <nav class="navbar">
        <a href="${pageContext.request.contextPath}/activities" class="logo">🎫 在线票务系统</a>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/activities">活动列表</a>
            <a href="${pageContext.request.contextPath}/orders">我的订单</a>
            <span class="user-info">欢迎，${sessionScope.user.username}</span>
            <a href="${pageContext.request.contextPath}/logout">退出</a>
        </div>
    </nav>

    <div class="container">
        <div class="page-header">
            <h1>📋 我的订单</h1>
            <p>查看您的所有购票记录</p>
        </div>

        <div class="card">
            <div class="card-header">订单列表</div>
            
            <c:if test="${empty orders}">
                <div class="alert alert-info">暂无订单记录，快去 <a href="${pageContext.request.contextPath}/activities">抢票</a> 吧！</div>
            </c:if>
            
            <c:if test="${not empty orders}">
                <div class="table-container">
                    <table>
                        <thead>
                            <tr>
                                <th>订单编号</th>
                                <th>活动名称</th>
                                <th>票种</th>
                                <th>数量</th>
                                <th>总价</th>
                                <th>状态</th>
                                <th>下单时间</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="order" items="${orders}">
                                <tr>
                                    <td><code>${order.orderNo}</code></td>
                                    <td>${order.activityName}</td>
                                    <td>${order.ticketType}</td>
                                    <td>${order.quantity}</td>
                                    <td style="color: #eb3349; font-weight: bold;">¥${order.totalPrice}</td>
                                    <td><span class="status status-${order.status}">${order.statusText}</span></td>
                                    <td><fmt:formatDate value="${order.createTime}" pattern="yyyy-MM-dd HH:mm:ss"/></td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:if>
        </div>
    </div>
</body>
</html>
