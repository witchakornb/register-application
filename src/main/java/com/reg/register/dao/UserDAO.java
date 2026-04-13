package com.reg.register.dao;

import com.reg.register.User;
import javafx.collections.ObservableList;
import java.sql.SQLException;

public interface UserDAO {
    User findByStudentId(String studentId) throws SQLException;
    ObservableList<User> findAll() throws SQLException;
    boolean insert(User user) throws SQLException;
    boolean update(User user) throws SQLException;
    boolean delete(String studentId) throws SQLException;
}
