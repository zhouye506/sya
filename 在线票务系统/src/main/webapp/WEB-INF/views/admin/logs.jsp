<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>交易日志 - 在线票务系统</title>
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
            <h1>📊 交易日志</h1>
            <p>查看所有抢购交易记录</p>
        </div>

        <div class="card">
            <div class="toolbar">
                <div class="card-header" style="margin: 0; padding: 0; border: none;">日志列表</div>
                <div>
                    <a href="${pageContext.request.contextPath}/admin/logs" class="btn btn-secondary btn-sm ${empty filter ? 'btn-primary' : ''}">全部</a>
                    <a href="${pageContext.request.contextPath}/admin/logs?filter=success" class="btn btn-secondary btn-sm ${filter == 'success' ? 'btn-success' : ''}">成功</a>
                    <a href="${pageContext.request.contextPath}/admin/logs?filter=failed" class="btn btn-secondary btn-sm ${filter == 'failed' ? 'btn-danger' : ''}">失败</a>
                </div>
            </div>
            
            <div class="toolbar" style="margin-top: 15px;">
                <div></div>
                <div>
                    <a href="${pageContext.request.contextPath}/admin/logs?action=export" class="btn btn-primary btn-sm">📥 导出全部日志</a>
                    <a href="${pageContext.request.contextPath}/admin/logs?action=export&filter=success" class="btn btn-success btn-sm">📥 导出成功日志</a>
                    <a href="${pageContext.request.contextPath}/admin/logs?action=export&filter=failed" class="btn btn-danger btn-sm">📥 导出失败日志</a>
                </div>
            </div>
            
            <c:if test="${empty logs}">
                <div class="alert alert-info" style="margin-top: 20px;">暂无交易日志</div>
            </c:if>
            
            <c:if test="${not empty logs}">
                <div class="table-container" style="margin-top: 20px;">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>用户</th>
                                <th>活动</th>
                                <th>订单号</th>
                                <th>操作</th>
                                <th>结果</th>
                                <th>详情</th>
                                <th>时间</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="log" items="${logs}">
                                <tr>
                                    <td>${log.id}</td>
                                    <td>${log.username}</td>
                                    <td>${log.activityName}</td>
                                    <td><code>${log.orderNo != null ? log.orderNo : '-'}</code></td>
                                    <td>${log.action}</td>
                                    <td><span class="status status-${log.result}">${log.resultText}</span></td>
                                    <td>${log.message}</td>
                                    <td><fmt:formatDate value="${log.createTime}" pattern="yyyy-MM-dd HH:mm:ss"/></td>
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
