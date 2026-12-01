<%@ page contentType="text/plain;charset=UTF-8" pageEncoding="UTF-8" %><%
    String dbState = "DOWN";
    try (java.sql.Connection c = com.score.util.DBUtil.getConnection()) {
        dbState = c.isValid(2) ? "UP" : "DOWN";
    } catch (Exception e) {
        dbState = "DOWN: " + e.getClass().getSimpleName();
    }
    out.print("status=OK;db=" + dbState + ";java=" + System.getProperty("java.version"));
%>
