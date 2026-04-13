package com.reg.register.dao.impl;

import com.reg.register.User;
import com.reg.register.config.ConnectionPool;
import com.reg.register.dao.UserDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;

public class UserDAOImpl implements UserDAO {
    private static final Logger logger = LoggerFactory.getLogger(UserDAOImpl.class);

    @Override
    public User findByStudentId(String studentId) throws SQLException {
        String sql = "SELECT * FROM user WHERE student_id = ?";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, studentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUser(rs);
                }
            }
        }
        return null;
    }

    @Override
    public ObservableList<User> findAll() throws SQLException {
        ObservableList<User> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM user";
        try (Connection conn = ConnectionPool.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                list.add(mapResultSetToUser(rs));
            }
        }
        return list;
    }

    @Override
    public boolean insert(User user) throws SQLException {
        String sql = "INSERT INTO user (student_id, firstname, lastname, password, gender, address, phone, department, role) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, user.getStu_id());
            pstmt.setString(2, user.getFirstname());
            pstmt.setString(3, user.getLastname());
            pstmt.setString(4, user.getPassword());
            pstmt.setString(5, user.getGender());
            pstmt.setString(6, user.getAddress());
            pstmt.setString(7, user.getPhone());
            pstmt.setString(8, user.getDepartment());
            pstmt.setString(9, user.getRole());
            
            return pstmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(User user) throws SQLException {
        String sql = "UPDATE user SET firstname = ?, lastname = ?, password = ?, gender = ?, address = ?, phone = ?, department = ?, role = ? WHERE student_id = ?";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, user.getFirstname());
            pstmt.setString(2, user.getLastname());
            pstmt.setString(3, user.getPassword());
            pstmt.setString(4, user.getGender());
            pstmt.setString(5, user.getAddress());
            pstmt.setString(6, user.getPhone());
            pstmt.setString(7, user.getDepartment());
            pstmt.setString(8, user.getRole());
            pstmt.setString(9, user.getStu_id());
            
            return pstmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(String studentId) throws SQLException {
        String sql = "DELETE FROM user WHERE student_id = ?";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, studentId);
            return pstmt.executeUpdate() > 0;
        }
    }

    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        return new User(
                rs.getString("ID"),
                rs.getString("student_id"),
                rs.getString("firstname"),
                rs.getString("lastname"),
                rs.getString("password"),
                rs.getString("gender"),
                rs.getString("address"),
                rs.getString("phone"),
                rs.getString("department"),
                rs.getString("role")
        );
    }
}
