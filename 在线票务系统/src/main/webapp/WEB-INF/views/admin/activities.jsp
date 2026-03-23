<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>活动管理 - 在线票务系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <nav class="navbar">
        <a href="${pageContext.request.contextPath}/admin/activities" class="logo">🎫 在线票务系统 (管理端)</a>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/admin/activities">活动管理</a>
            <a href="${pageContext.request.contextPath}/admin/logs">交易日志</a>
            <span class="user-info">管理员：${sessionScope.user.username}</span>
            <a href="${pageContext.request.contextPath}/logout">退出</a>
        </div>
    </nav>

    <div class="container">
        <div class="page-header">
            <h1>🎯 活动管理</h1>
            <p>创建和管理抢购活动</p>
        </div>

        <div class="card">
            <div class="toolbar">
                <div class="card-header" style="margin: 0; padding: 0; border: none;">活动列表</div>
                <a href="${pageContext.request.contextPath}/admin/activities?action=add" class="btn btn-primary">+ 创建新活动</a>
            </div>
            
            <c:if test="${param.msg == 'added'}">
                <div class="alert alert-success">活动创建成功！</div>
            </c:if>

            <form class="search-form" method="get" action="${pageContext.request.contextPath}/admin/activities">
                <div class="form-group">
                    <label>活动名称</label>
                    <input type="text" name="name" value="${searchName}" placeholder="搜索活动名称...">
                </div>
                <div class="form-group">
                    <button type="submit" class="btn btn-primary">搜索</button>
                    <a href="${pageContext.request.contextPath}/admin/activities" class="btn btn-secondary">重置</a>
                </div>
            </form>
            
            <c:if test="${empty activities}">
                <div class="alert alert-info">暂无活动数据</div>
            </c:if>
            
            <c:if test="${not empty activities}">
                <div class="table-container">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>活动名称</th>
                                <th>票种</th>
                                <th>票价</th>
                                <th>库存 (剩余/总数)</th>
                                <th>开始时间</th>
                                <th>结束时间</th>
                                <th style="min-width: 150px;">状态</th>
                                <th>创建时间</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="activity" items="${activities}">
                                <tr>
                                    <td>${activity.id}</td>
                                    <td><strong>${activity.name}</strong></td>
                                    <td>${activity.ticketType}</td>
                                    <td style="color: #eb3349; font-weight: bold;">¥${activity.price}</td>
                                    <td>${activity.remainStock} / ${activity.totalStock}</td>
                                    <td><fmt:formatDate value="${activity.startTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                                    <td><fmt:formatDate value="${activity.endTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                                    <td><span class="status status-${activity.status}">${activity.statusText}</span></td>
                                    <td><fmt:formatDate value="${activity.createTime}" pattern="yyyy-MM-dd HH:mm"/></td>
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
