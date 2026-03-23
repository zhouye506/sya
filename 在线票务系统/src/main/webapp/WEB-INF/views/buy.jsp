<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>购票 - 在线票务系统</title>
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
            <h1>🎫 购买门票</h1>
            <p>${activity.name}</p>
        </div>

        <div class="card">
            <div class="card-header">活动详情</div>
            
            <c:if test="${activity == null}">
                <div class="alert alert-danger">活动不存在</div>
            </c:if>
            
            <c:if test="${activity != null}">
                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 30px;">
                    <div>
                        <div class="form-group">
                            <label>活动名称</label>
                            <p style="font-size: 18px; font-weight: bold;">${activity.name}</p>
                        </div>
                        <div class="form-group">
                            <label>活动描述</label>
                            <p>${activity.description}</p>
                        </div>
                        <div class="form-group">
                            <label>票种</label>
                            <p>${activity.ticketType}</p>
                        </div>
                        <div class="form-group">
                            <label>票价</label>
                            <p style="font-size: 24px; color: #eb3349; font-weight: bold;">¥${activity.price}</p>
                        </div>
                    </div>
                    <div>
                        <div class="form-group">
                            <label>开始时间</label>
                            <p><fmt:formatDate value="${activity.startTime}" pattern="yyyy-MM-dd HH:mm:ss"/></p>
                        </div>
                        <div class="form-group">
                            <label>结束时间</label>
                            <p><fmt:formatDate value="${activity.endTime}" pattern="yyyy-MM-dd HH:mm:ss"/></p>
                        </div>
                        <div class="form-group">
                            <label>剩余库存</label>
                            <p style="color: #28a745; font-weight: bold;">${activity.remainStock} / ${activity.totalStock}</p>
                        </div>
                        <div class="form-group">
                            <label>活动状态</label>
                            <span class="status status-${activity.status}">${activity.statusText}</span>
                        </div>
                    </div>
                </div>

                <hr style="margin: 30px 0; border: none; border-top: 1px solid #eee;">

                <div class="card-header">购票操作</div>
                
                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 30px;">
                    <!-- 普通购票 -->
                    <div style="padding: 20px; background: #f8f9fa; border-radius: 10px;">
                        <h4 style="margin-bottom: 15px;">🎟️ 单张购票</h4>
                        <div class="form-group">
                            <label>购买数量</label>
                            <input type="number" id="quantity" value="1" min="1" max="${activity.remainStock}">
                        </div>
                        <button class="btn btn-success" onclick="buyTicket()">立即购买</button>
                    </div>
                    
                    <!-- 并发模拟购票 -->
                    <div style="padding: 20px; background: #fff3cd; border-radius: 10px;">
                        <h4 style="margin-bottom: 15px;">⚡ 并发抢票模拟</h4>
                        <div class="form-group">
                            <label>并发请求数量</label>
                            <input type="number" id="threadCount" value="10" min="1" max="100">
                        </div>
                        <button class="btn btn-warning" onclick="simulateBuy()">开始模拟</button>
                        <p style="font-size: 12px; color: #856404; margin-top: 10px;">
                            * 通过线程池模拟大量并发购票请求
                        </p>
                    </div>
                </div>

                <!-- 结果显示区域 -->
                <div id="resultArea" class="result-box" style="display: none;">
                    <h4>📊 购票结果</h4>
                    <div id="resultContent"></div>
                </div>
            </c:if>
            
            <div style="margin-top: 30px;">
                <a href="${pageContext.request.contextPath}/activities" class="btn btn-secondary">返回活动列表</a>
            </div>
        </div>
    </div>

    <script>
        function buyTicket() {
            var quantity = document.getElementById('quantity').value;
            var activityId = ${activity.id};
            
            fetch('${pageContext.request.contextPath}/buy', {
                method: 'POST',
                headers: {'Content-Type': 'application/x-www-form-urlencoded'},
                body: 'activityId=' + activityId + '&quantity=' + quantity
            })
            .then(response => response.json())
            .then(data => {
                showResult(data);
                if (data.success) {
                    setTimeout(() => location.reload(), 2000);
                }
            })
            .catch(err => {
                showResult({success: false, message: '请求失败: ' + err});
            });
        }

        function simulateBuy() {
            var threadCount = document.getElementById('threadCount').value;
            var activityId = ${activity.id};
            
            document.getElementById('resultArea').style.display = 'block';
            document.getElementById('resultContent').innerHTML = '<p>⏳ 正在模拟 ' + threadCount + ' 个并发请求...</p>';
            
            fetch('${pageContext.request.contextPath}/buy', {
                method: 'POST',
                headers: {'Content-Type': 'application/x-www-form-urlencoded'},
                body: 'activityId=' + activityId + '&simulate=true&threadCount=' + threadCount
            })
            .then(response => response.json())
            .then(data => {
                if (data.success) {
                    var html = '<div class="result-item"><span>成功数量</span><span style="color: #28a745; font-weight: bold;">' + data.successCount + '</span></div>';
                    html += '<div class="result-item"><span>失败数量</span><span style="color: #dc3545; font-weight: bold;">' + data.failCount + '</span></div>';
                    html += '<div class="result-item"><span>耗时</span><span>' + data.timeMs + ' ms</span></div>';
                    document.getElementById('resultContent').innerHTML = html;
                    setTimeout(() => location.reload(), 3000);
                } else {
                    showResult(data);
                }
            })
            .catch(err => {
                showResult({success: false, message: '请求失败: ' + err});
            });
        }

        function showResult(data) {
            var resultArea = document.getElementById('resultArea');
            var resultContent = document.getElementById('resultContent');
            resultArea.style.display = 'block';
            
            if (data.success) {
                resultContent.innerHTML = '<div class="alert alert-success">' + data.message + '</div>';
            } else {
                resultContent.innerHTML = '<div class="alert alert-danger">' + data.message + '</div>';
            }
        }
    </script>
</body>
</html>
