<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>成绩列表</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        .pass { color: #1f8f4e; }
        .fail { color: #d93025; }
        .edit-form { display: inline-flex; gap: 4px; }
        .edit-form input { width: 70px; padding: 4px; }
    </style>
</head>
<body>
<div class="container">
    <h1>成绩列表</h1>

    <div class="toolbar">
        <form action="listScore" method="get" class="search-form">
            <input type="text" name="keyword" value="${keyword}" placeholder="按姓名/课程搜索">
            <button type="submit" class="btn">搜索</button>
        </form>
        <a class="btn" href="addScore.jsp">录入成绩</a>
    </div>

    <c:if test="${not empty error}">
        <div class="msg error">${error}</div>
    </c:if>

    <c:if test="${empty scoreList}">
        <div class="msg">暂无成绩数据</div>
    </c:if>

    <c:if test="${not empty scoreList}">
        <table class="score-table">
            <thead>
            <tr>
                <th>ID</th>
                <th>学号</th>
                <th>姓名</th>
                <th>课程</th>
                <th>成绩</th>
                <th>录入时间</th>
                <th>最后修改</th>
                <th>操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="s" items="${scoreList}">
                <tr>
                    <td>${s.id}</td>
                    <td>${s.sno}</td>
                    <td>${s.studentName}</td>
                    <td>${s.courseName}</td>
                    <td>
                        <c:choose>
                            <c:when test="${s.score >= 60}"><span class="pass">${s.score}</span></c:when>
                            <c:otherwise><span class="fail">${s.score}</span></c:otherwise>
                        </c:choose>
                    </td>
                    <td><fmt:formatDate value="${s.createTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                    <td>
                        <c:choose>
                            <c:when test="${not empty s.updateBy}">
                                ${s.updateBy} <fmt:formatDate value="${s.updateTime}" pattern="yyyy-MM-dd HH:mm"/>
                            </c:when>
                            <c:otherwise>-</c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <form class="edit-form" action="updateScore" method="post">
                            <input type="hidden" name="sno" value="${s.sno}">
                            <input type="hidden" name="studentName" value="${s.studentName}">
                            <input type="hidden" name="courseName" value="${s.courseName}">
                            <input type="number" name="score" min="0" max="100" step="0.5" value="${s.score}">
                            <button type="submit" class="btn">保存</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>

    <div class="actions">
        <a class="btn btn-plain" href="index.jsp">返回首页</a>
        <a class="btn btn-plain" href="logout">退出登录</a>
    </div>
</div>
</body>
</html>
