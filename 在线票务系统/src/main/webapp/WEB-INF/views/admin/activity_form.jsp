<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>创建活动 - 在线票务系统</title>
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
            <h1>✨ 创建新活动</h1>
            <p>设置抢购活动的详细信息</p>
        </div>

        <div class="card">
            <div class="card-header">活动信息</div>
            
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            
            <form method="post" action="${pageContext.request.contextPath}/admin/activities">
                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 20px;">
                    <div class="form-group">
                        <label>活动名称 *</label>
                        <input type="text" name="name" required placeholder="请输入活动名称">
                    </div>
                    <div class="form-group">
                        <label>票种 *</label>
                        <input type="text" name="ticketType" required placeholder="如：VIP票、普通票">
                    </div>
                    <div class="form-group">
                        <label>票价 (元) *</label>
                        <input type="number" name="price" required step="0.01" min="0" placeholder="请输入票价">
                    </div>
                    <div class="form-group">
                        <label>初始库存 *</label>
                        <input type="number" name="totalStock" required min="1" placeholder="请输入库存数量">
                    </div>
                    <div class="form-group">
                        <label>开始时间 *</label>
                        <input type="datetime-local" name="startTime" required>
                    </div>
                    <div class="form-group">
                        <label>结束时间 *</label>
                        <input type="datetime-local" name="endTime" required>
                    </div>
                    <div class="form-group">
                        <label>活动状态 *</label>
                        <select name="status" required>
                            <option value="upcoming">即将开始</option>
                            <option value="ongoing">进行中</option>
                            <option value="ended">已结束</option>
                        </select>
                    </div>
                </div>
                <div class="form-group">
                    <label>活动描述</label>
                    <textarea name="description" rows="3" placeholder="请输入活动描述..."></textarea>
                </div>
                <div class="form-group" style="margin-top: 30px;">
                    <button type="submit" class="btn btn-primary">创建活动</button>
                    <a href="${pageContext.request.contextPath}/admin/activities" class="btn btn-secondary">取消</a>
                </div>
            </form>
        </div>
    </div>
</body>
</html>
