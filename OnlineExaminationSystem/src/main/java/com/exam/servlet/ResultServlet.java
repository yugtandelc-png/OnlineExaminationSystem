
package com.exam.servlet;

import java.io.IOException;
import java.sql.*;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

import com.exam.model.Student;
import com.exam.util.DBConnection;

@WebServlet("/ResultServlet")
public class ResultServlet extends HttpServlet {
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

        Object resultId = session.getAttribute("resultId");

        if (resultId == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        Student student =
            (Student) session.getAttribute("student");

        String sql = "SELECT * FROM results "
                   + "WHERE id=? AND student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, (Integer) resultId);
            ps.setInt(2, student.getId());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                request.setAttribute(
                    "total", rs.getInt("total_questions"));

                request.setAttribute(
                    "correct", rs.getInt("correct_answers"));

                request.setAttribute(
                    "marks", rs.getInt("marks"));

                request.getRequestDispatcher("result.jsp")
                       .forward(request, response);

            } else {
                response.sendRedirect("index.jsp");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("index.jsp");
        }
    }
}
