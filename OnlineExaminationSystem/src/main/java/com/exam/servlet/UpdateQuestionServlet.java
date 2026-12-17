
package com.exam.servlet;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

import com.exam.dao.QuestionDAO;

@WebServlet("/UpdateQuestionServlet")
public class UpdateQuestionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("admin") == null) {

            response.sendRedirect("admin-login.jsp");
            return;
        }

        try {

            int id = Integer.parseInt(
                request.getParameter("id"));

            int answer = Integer.parseInt(
                request.getParameter("answer"));

            if(answer < 1 || answer > 4) {
                response.sendRedirect("edit-question.jsp?id=" + id);
                return;
            }

            QuestionDAO dao = new QuestionDAO();

            dao.updateQuestion(
                id,
                request.getParameter("question"),
                request.getParameter("option1"),
                request.getParameter("option2"),
                request.getParameter("option3"),
                request.getParameter("option4"),
                answer
            );

            response.sendRedirect("admin-dashboard.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("admin-dashboard.jsp?error=1");
        }
    }
}
	