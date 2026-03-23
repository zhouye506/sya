<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>登录 - 在线票务系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="auth-container">
        <div class="auth-card">
            <div class="logo-icon">🎫</div>
            <h2>在线票务系统</h2>
            
            <c:if test="${param.msg == 'registered'}">
                <div class="alert alert-success">注册成功，请登录！</div>
            </c:if>
            
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            
            <form method="post" action="${pageContext.request.contextPath}/login">
                <div class="form-group">
                    <label>用户名</label>
                    <input type="text" name="username" required placeholder="请输入用户名">
                </div>
                <div class="form-group">
                    <label>密码</label>
                    <input type="password" name="password" required placeholder="请输入密码">
                </div>
                <div class="form-group">
                    <button type="submit" class="btn btn-primary" style="width: 100%;">登 录</button>
                </div>
            </form>
            
            <p style="text-align: center; color: #666; margin-top: 20px;">
                还没有账号？<a href="${pageContext.request.contextPath}/register" style="color: #667eea;">立即注册</a>
            </p>
            
            <div style="margin-top: 30px; padding-top: 20px; border-top: 1px solid #eee; text-align: center; color: #999; font-size: 12px;">
                <p>测试账号：admin / admin123 (管理员)</p>
                <p>测试账号：user1 / 123456 (普通用户)</p>
            </div>
        </div>
    </div>
</body>
</html>
