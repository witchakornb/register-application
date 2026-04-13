package com.reg.register.dao.impl;

import com.reg.register.Course;
import com.reg.register.config.ConnectionPool;
import com.reg.register.dao.CourseDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class CourseDAOImpl implements CourseDAO {
    @Override
    public ObservableList<Course> findAll() throws SQLException {
        ObservableList<Course> courses = FXCollections.observableArrayList();
        String sql = "SELECT * FROM course";
        try (Connection conn = ConnectionPool.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                courses.add(mapResultSetToCourse(rs));
            }
        }
        return courses;
    }

    @Override
    public Course findByCourseId(String courseId) throws SQLException {
        String sql = "SELECT * FROM course WHERE ID_course = ?";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, courseId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCourse(rs);
                }
            }
        }
        return null;
    }

    @Override
    public boolean insert(Course course) throws SQLException {
        String sql = "INSERT INTO course (ID_course, thai_name, eng_name, belong) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, course.getId_course());
            pstmt.setString(2, course.getThaiName());
            pstmt.setString(3, course.getEngName());
            pstmt.setString(4, course.getBelong());
            
            return pstmt.executeUpdate() > 0;
        }
    }

    private Course mapResultSetToCourse(ResultSet rs) throws SQLException {
        return new Course(
                rs.getString("C_ID"),
                rs.getString("ID_course"),
                rs.getString("Thai_name"),
                rs.getString("Eng_name"),
                rs.getString("belong")
        );
    }
}
