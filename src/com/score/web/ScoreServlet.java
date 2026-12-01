package com.score.web;

import com.score.service.ScoreService;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 成绩列表：接收 keyword，调用 Service，转发到 list.jsp
 */
@WebServlet("/listScore")
public class ScoreServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ScoreService service = new ScoreService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        request.setAttribute("scoreList", service.list(keyword));
        request.setAttribute("keyword", keyword == null ? "" : keyword);
        request.getRequestDispatcher("/list.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
