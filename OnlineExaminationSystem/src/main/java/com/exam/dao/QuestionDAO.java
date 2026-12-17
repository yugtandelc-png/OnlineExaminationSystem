
package com.exam.dao;

import java.sql.*;
import java.util.*;

import com.exam.model.Question;
import com.exam.util.DBConnection;

public class QuestionDAO {

    public boolean addQuestion(
        String question,
        String op1,
        String op2,
        String op3,
        String op4,
        int answer) {

        String sql = "INSERT INTO questions "
            + "(question,option1,option2,option3,option4,correct_answer) "
            + "VALUES(?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, question);
            ps.setString(2, op1);
            ps.setString(3, op2);
            ps.setString(4, op3);
            ps.setString(5, op4);
            ps.setInt(6, answer);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<Question> getAllQuestions() {

        List<Question> list = new ArrayList<>();

        String sql = "SELECT * FROM questions ORDER BY id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Question q = new Question();

                q.setId(rs.getInt("id"));
                q.setQuestion(rs.getString("question"));
                q.setOption1(rs.getString("option1"));
                q.setOption2(rs.getString("option2"));
                q.setOption3(rs.getString("option3"));
                q.setOption4(rs.getString("option4"));

                list.add(q);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean deleteQuestion(int id) {

        String sql = "DELETE FROM questions WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public int getCorrectAnswer(int id) {

        String sql =
            "SELECT correct_answer FROM questions WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("correct_answer");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }



public Question getQuestion(int id) {

    String sql = "SELECT * FROM questions WHERE id=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            Question q = new Question();

            q.setId(rs.getInt("id"));
            q.setQuestion(rs.getString("question"));
            q.setOption1(rs.getString("option1"));
            q.setOption2(rs.getString("option2"));
            q.setOption3(rs.getString("option3"));
            q.setOption4(rs.getString("option4"));

            return q;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}

public boolean updateQuestion(
    int id, String question,
    String op1, String op2,
    String op3, String op4,
    int answer) {

    String sql = "UPDATE questions SET question=?, "
        + "option1=?, option2=?, option3=?, "
        + "option4=?, correct_answer=? WHERE id=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, question);
        ps.setString(2, op1);
        ps.setString(3, op2);
        ps.setString(4, op3);
        ps.setString(5, op4);
        ps.setInt(6, answer);
        ps.setInt(7, id);

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}
}