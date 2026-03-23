<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>活动列表 - 在线票务系统</title>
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
            <h1>🎉 热门活动</h1>
            <p>精选优质演出活动，快来抢票吧！</p>
        </div>

        <div class="card">
            <form class="search-form" method="get" action="${pageContext.request.contextPath}/activities">
                <div class="form-group">
                    <label>活动名称</label>
                    <input type="text" name="name" value="${searchName}" placeholder="搜索活动名称...">
                </div>
                <div class="form-group">
                    <label>活动日期</label>
                    <input type="date" name="date" value="${searchDate}">
                </div>
                <div class="form-group">
                    <button type="submit" class="btn btn-primary">搜索</button>
                    <a href="${pageContext.request.contextPath}/activities" class="btn btn-secondary">重置</a>
                </div>
            </form>

            <c:if test="${empty activities}">
                <div class="alert alert-info">暂无活动数据</div>
            </c:if>

            <div class="activity-grid">
                <c:forEach var="activity" items="${activities}">
                    <div class="activity-card">
                        <div class="card-body">
                            <h3>${activity.name}</h3>
                            <div class="info-row">
                                <span>票种</span>
                                <span>${activity.ticketType}</span>
                            </div>
                            <div class="info-row">
                                <span>开始时间</span>
                                <span><fmt:formatDate value="${activity.startTime}" pattern="yyyy-MM-dd HH:mm"/></span>
                            </div>
                            <div class="info-row">
                                <span>结束时间</span>
                                <span><fmt:formatDate value="${activity.endTime}" pattern="yyyy-MM-dd HH:mm"/></span>
                            </div>
                            <div class="price">¥${activity.price}</div>
                            <div class="info-row">
                                <span class="stock">剩余库存: ${activity.remainStock}/${activity.totalStock}</span>
                                <span class="status status-${activity.status}">${activity.statusText}</span>
                            </div>
                        </div>
                        <div class="card-footer">
                            <span style="color: #666; font-size: 14px;">${activity.description}</span>
                            <a href="${pageContext.request.contextPath}/buy?id=${activity.id}" class="btn btn-success btn-sm">立即抢票</a>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </div>
    </div>
</body>
</html>
