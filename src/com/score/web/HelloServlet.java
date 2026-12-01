package com.score.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 实验一用的 Servlet 生命周期演示：init 只执行一次，service 每次请求执行
 */
@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    public void init() throws ServletException {
        getServletContext().log("init() 执行，Servlet 实例化完成，只执行一次");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        getServletContext().log("service() 处理一次 GET 请求，URI=" + req.getRequestURI());
        String name = req.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            name = "同学";
        }
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html><html lang=\"zh-CN\"><head><meta charset=\"UTF-8\">"
                + "<title>Hello Servlet</title></head><body>");
        out.println("<h1 style=\"font-family:sans-serif\">你好，" + name + "</h1>");
        out.println("<p style=\"font-family:sans-serif\">当前服务器时间："
                + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + "</p>");
        out.println("<p style=\"font-family:sans-serif\">本页由 com.score.web.HelloServlet 生成，"
                + "init() 只在首次加载时执行一次，service() 每次请求都会执行。</p>");
        out.println("</body></html>");
    }
}