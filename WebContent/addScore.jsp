<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>录入成绩</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h1>录入成绩</h1>

    <%
        Object err = request.getAttribute("error");
        if (err != null) {
    %>
    <div class="msg error"><%= err %></div>
    <% } %>

    <form action="addScore" method="post" class="score-form">
        <label>学号
            <input type="text" name="sno" required placeholder="请输入学号">
        </label>
        <label>学生姓名
            <input type="text" name="studentName" required placeholder="请输入学生姓名">
        </label>
        <label>课程名称
            <input type="text" name="courseName" required placeholder="请输入课程名称">
        </label>
        <label>成绩
            <input type="number" name="score" min="0" max="100" step="0.5" required placeholder="0 ~ 100">
        </label>
        <div class="actions">
            <button type="submit" class="btn">保存</button>
            <a class="btn btn-plain" href="listScore">返回列表</a>
        </div>
    </form>
</div>
</body>
</html>
