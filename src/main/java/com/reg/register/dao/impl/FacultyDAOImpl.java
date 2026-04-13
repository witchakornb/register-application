package com.reg.register.dao.impl;

import com.reg.register.config.ConnectionPool;
import com.reg.register.dao.FacultyDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class FacultyDAOImpl implements FacultyDAO {
    @Override
    public ObservableList<String> findAllNames() throws SQLException {
        ObservableList<String> names = FXCollections.observableArrayList();
        String sql = "SELECT name FROM faculties";
        try (Connection conn = ConnectionPool.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                names.add(rs.getString("name"));
            }
        }
        return names;
    }
}
