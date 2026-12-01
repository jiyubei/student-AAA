<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>登录 - 学生成绩管理系统</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h1>学生成绩管理系统</h1>
    <p class="sub">教师登录</p>

    <%
        Object err = request.getAttribute("error");
        if (err != null) {
    %>
    <div class="msg error"><%= err %></div>
    <% } %>

    <form action="login" method="post" class="score-form">
        <label>用户名
            <input type="text" name="username" required placeholder="请输入用户名">
        </label>
        <label>密码
            <input type="password" name="password" required placeholder="请输入密码">
        </label>
        <div class="actions">
            <button type="submit" class="btn">登录</button>
        </div>
    </form>
    <p class="intro">测试账号 teacher / 123456</p>
</div>
</body>
</html>
