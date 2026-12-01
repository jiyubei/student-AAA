package com.score.web;

import com.score.entity.Score;
import com.score.entity.User;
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
 * 修改成绩：写入修改人与修改时间，用于留痕
 */
@WebServlet("/updateScore")
public class UpdateScoreServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ScoreService service = new ScoreService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("LOGIN_USER");
        String operator = user == null ? null : user.getUsername();

        Score score = new Score();
        score.setSno(request.getParameter("sno"));
        score.setStudentName(request.getParameter("studentName"));
        score.setCourseName(request.getParameter("courseName"));
        try {
            score.setScore(Double.valueOf(request.getParameter("score")));
            service.update(score, operator);
            response.sendRedirect(request.getContextPath() + "/listScore");
        } catch (NumberFormatException e) {
            request.setAttribute("error", "成绩格式不正确，请输入数字！");
            request.getRequestDispatcher("/listScore").forward(request, response);
        } catch (BusinessException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/listScore").forward(request, response);
        }
    }
}
