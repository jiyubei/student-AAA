package com.score.web;

import com.score.entity.Score;
import com.score.exception.BusinessException;
import com.score.service.ScoreService;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 新增成绩：收集参数 -> Service 校验 -> 成功跳列表，失败回显
 */
@WebServlet("/addScore")
public class AddScoreServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ScoreService service = new ScoreService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/addScore.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String sno = request.getParameter("sno");
        String name = request.getParameter("studentName");
        String course = request.getParameter("courseName");
        String scoreStr = request.getParameter("score");

        Score score = new Score();
        score.setSno(sno == null ? null : sno.trim());
        score.setStudentName(name == null ? null : name.trim());
        score.setCourseName(course == null ? null : course.trim());
        try {
            score.setScore(Double.valueOf(scoreStr));
        } catch (NumberFormatException e) {
            request.setAttribute("error", "成绩格式不正确，请输入数字！");
            request.getRequestDispatcher("/addScore.jsp").forward(request, response);
            return;
        }

        try {
            service.add(score);
            response.sendRedirect(request.getContextPath() + "/listScore");
        } catch (BusinessException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/addScore.jsp").forward(request, response);
        }
    }
}
