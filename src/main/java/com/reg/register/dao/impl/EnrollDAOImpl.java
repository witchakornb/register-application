package com.reg.register.dao.impl;

import com.reg.register.Enroll;
import com.reg.register.config.ConnectionPool;
import com.reg.register.dao.EnrollDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class EnrollDAOImpl implements EnrollDAO {
    @Override
    public ObservableList<Enroll> findAll() throws SQLException {
        ObservableList<Enroll> enrolls = FXCollections.observableArrayList();
        String sql = "SELECT * FROM enroll";
        try (Connection conn = ConnectionPool.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                enrolls.add(new Enroll(
                        rs.getString("E_ID"),
                        rs.getString("student_ID"),
                        rs.getString("course_ID")
                ));
            }
        }
        return enrolls;
    }

    @Override
    public boolean insert(String studentId, String courseId) throws SQLException {
        String sql = "INSERT INTO enroll (student_ID, course_ID) VALUES (?, ?)";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, studentId);
            pstmt.setString(2, courseId);
            
            return pstmt.executeUpdate() > 0;
        }
    }
}
