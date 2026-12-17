
package com.exam.servlet;

import java.io.IOException;
import java.sql.*;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

import com.exam.dao.QuestionDAO;
import com.exam.model.Student;
import com.exam.util.DBConnection;

@WebServlet("/SubmitExamServlet")
public class SubmitExamServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("student") == null) {

            response.sendRedirect("login.jsp");
            return;
        }

        Student student =
            (Student) session.getAttribute("student");

        int total = 0;
        int correct = 0;

        QuestionDAO dao = new QuestionDAO();

        String[] ids = request.getParameterValues("qid");

        if (ids != null) {

            total = ids.length;

            for (String id : ids) {

                int questionId = Integer.parseInt(id);

                String submitted =
                    request.getParameter("answer_" + id);

                if (submitted != null) {

                    int answer =
                        Integer.parseInt(submitted);

                    int correctAnswer =
                        dao.getCorrectAnswer(questionId);

                    if (answer == correctAnswer) {
                        correct++;
                    }
                }
            }
        }

        int marks = correct;

        String sql = "INSERT INTO results "
            + "(student_id,total_questions,correct_answers,marks) "
            + "VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, student.getId());
            ps.setInt(2, total);
            ps.setInt(3, correct);
            ps.setInt(4, marks);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                session.setAttribute(
                    "resultId", rs.getInt(1));
            }

            response.sendRedirect("ResultServlet");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("index.jsp?error=1");
        }
    }
}
