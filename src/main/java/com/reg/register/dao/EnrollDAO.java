package com.reg.register.dao;

import com.reg.register.Enroll;
import javafx.collections.ObservableList;
import java.sql.SQLException;

public interface EnrollDAO {
    ObservableList<Enroll> findAll() throws SQLException;
    boolean insert(String studentId, String courseId) throws SQLException;
}
