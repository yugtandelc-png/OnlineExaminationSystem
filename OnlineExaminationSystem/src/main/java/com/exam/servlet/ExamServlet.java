
package com.exam.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

import com.exam.dao.QuestionDAO;
import com.exam.model.Question;

@WebServlet("/ExamServlet")
public class ExamServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
    protected void doGet(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("student") == null) {

            response.sendRedirect("login.jsp");
            return;
        }

        QuestionDAO dao = new QuestionDAO();

        List<Question> questions = dao.getAllQuestions();

        request.setAttribute("questions", questions);

        request.getRequestDispatcher("exam.jsp")
               .forward(request, response);
    }
}
