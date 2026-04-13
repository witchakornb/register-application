package com.reg.register.dao;

import com.reg.register.Course;
import javafx.collections.ObservableList;
import java.sql.SQLException;

public interface CourseDAO {
    ObservableList<Course> findAll() throws SQLException;
    Course findByCourseId(String courseId) throws SQLException;
    boolean insert(Course course) throws SQLException;
}
