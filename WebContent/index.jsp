<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>学生成绩管理系统 - 首页</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h1>学生成绩管理系统</h1>
    <p class="sub">JavaEE8 + JSP + Servlet + JSTL + JDBC</p>

    <div class="menu">
        <a class="btn" href="listScore">成绩列表</a>
        <a class="btn" href="addScore.jsp">录入成绩</a>
        <a class="btn btn-plain" href="logout">退出登录</a>
    </div>

    <div class="intro">
        <p>登录后可按学号、姓名、课程维护学生成绩，系统对成绩范围、重复录入与修改留痕做业务约束。</p>
        <p>技术栈：JavaEE8（javax.servlet.*）、Tomcat9、MySQL8、JSTL。</p>
    </div>
</div>
</body>
</html>
