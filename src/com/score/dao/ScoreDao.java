package com.score.dao;

import com.score.entity.Score;
import com.score.util.DBUtil;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 成绩 DAO：JDBC 访问 MySQL，SQL 中的参数一律使用 PreparedStatement 占位符
 */
public class ScoreDao {

    /** 按关键词查询，keyword 为空时返回全部 */
    public List<Score> findAll(String keyword) {
        List<Score> list = new ArrayList<>();
        String sql = "SELECT id, sno, student_name, course_name, score, create_time, update_by, update_time "
                + "FROM t_score ";
        boolean hasKeyword = keyword != null && !keyword.trim().isEmpty();
        if (hasKeyword) {
            sql += "WHERE student_name LIKE ? OR course_name LIKE ? ";
        }
        sql += "ORDER BY id DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (hasKeyword) {
                ps.setString(1, "%" + keyword.trim() + "%");
                ps.setString(2, "%" + keyword.trim() + "%");
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /** 判断同一学生同一课程是否已有记录 */
    public boolean exists(String sno, String courseName) {
        String sql = "SELECT 1 FROM t_score WHERE sno = ? AND course_name = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sno);
            ps.setString(2, courseName);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean add(Score score) {
        String sql = "INSERT INTO t_score (sno, student_name, course_name, score) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, score.getSno());
            ps.setString(2, score.getStudentName());
            ps.setString(3, score.getCourseName());
            ps.setDouble(4, score.getScore());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /** 修改成绩并记录修改人 */
    public boolean update(Score score, String operator) {
        String sql = "UPDATE t_score SET score = ?, update_by = ?, update_time = NOW() "
                + "WHERE sno = ? AND course_name = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, score.getScore());
            ps.setString(2, operator);
            ps.setString(3, score.getSno());
            ps.setString(4, score.getCourseName());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Score mapRow(ResultSet rs) throws SQLException {
        Score s = new Score();
        s.setId(rs.getInt("id"));
        s.setSno(rs.getString("sno"));
        s.setStudentName(rs.getString("student_name"));
        s.setCourseName(rs.getString("course_name"));
        s.setScore(rs.getDouble("score"));
        s.setCreateTime(rs.getTimestamp("create_time"));
        s.setUpdateBy(rs.getString("update_by"));
        s.setUpdateTime(rs.getTimestamp("update_time"));
        return s;
    }
}
