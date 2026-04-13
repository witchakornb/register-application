package com.reg.register;

import com.reg.register.config.ConnectionPool;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;

/**
 * Database connection handler using HikariCP connection pooling
 * Provides methods for database operations with proper resource management
 */
public class ConnectDB {
    private static final Logger logger = LoggerFactory.getLogger(ConnectDB.class);

    /**
     * Initialize database connection pool
     * Call this once at application startup
     */
    public static void init() {
        try {
            ConnectionPool.initialize();
            logger.info("Database initialized successfully");
        } catch (Exception e) {
            logger.error("Failed to initialize database", e);
            throw new RuntimeException("Database initialization failed", e);
        }
    }

    /**
     * Close database resources
     * Call this at application shutdown
     */
    public static void shutdown() {
        ConnectionPool.shutdown();
    }

    /**
     * Get a connection from the pool
     * @return Connection object
     * @throws SQLException if connection cannot be obtained
     */
    public Connection getConnection() throws SQLException {
        return ConnectionPool.getConnection();
    }

    /**
     * Get all users from database
     * @return ObservableList of User objects
     */
    public ObservableList<User> getDataUser() {
        ObservableList<User> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM user";

        try (Connection conn = ConnectionPool.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                User user = new User(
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
                list.add(user);
            }
        } catch (SQLException e) {
            logger.error("Error fetching users from database", e);
        }
        return list;
    }

    /**
     * Get all courses from database
     * @return ObservableList of Course objects
     */
    public ObservableList<Course> getDataCourse() {
        ObservableList<Course> courses = FXCollections.observableArrayList();
        String sql = "SELECT * FROM course";

        try (Connection conn = ConnectionPool.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Course course = new Course(
                        rs.getString("C_ID"),
                        rs.getString("ID_course"),
                        rs.getString("Thai_name"),
                        rs.getString("Eng_name"),
                        rs.getString("belong")
                );
                courses.add(course);
            }
        } catch (SQLException e) {
            logger.error("Error fetching courses from database", e);
        }
        return courses;
    }

    /**
     * Get all departments from database
     * @return ObservableList of department names
     */
    public ObservableList<String> getDataDepartments() {
        ObservableList<String> departments = FXCollections.observableArrayList();
        String sql = "SELECT * FROM department";

        try (Connection conn = ConnectionPool.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                departments.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            logger.error("Error fetching departments from database", e);
        }
        return departments;
    }

    /**
     * Get all enrollments from database
     * @return ObservableList of Enroll objects
     */
    public ObservableList<Enroll> getDataEnrolls() {
        ObservableList<Enroll> enrolls = FXCollections.observableArrayList();
        String sql = "SELECT * FROM enroll";

        try (Connection conn = ConnectionPool.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Enroll enroll = new Enroll(
                        rs.getString("E_ID"),
                        rs.getString("student_ID"),
                        rs.getString("course_ID")
                );
                enrolls.add(enroll);
            }
        } catch (SQLException e) {
            logger.error("Error fetching enrollments from database", e);
        }
        return enrolls;
    }

    /**
     * Get all faculties from database
     * @return ObservableList of faculty names
     */
    public ObservableList<String> getFaculties() {
        ObservableList<String> faculties = FXCollections.observableArrayList();
        String sql = "SELECT * FROM faculties";

        try (Connection conn = ConnectionPool.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                faculties.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            logger.error("Error fetching faculties from database", e);
        }
        return faculties;
    }

    /**
     * Execute insert/update/delete query with PreparedStatement
     * @param sql SQL query with placeholders (?)
     * @param params Query parameters
     * @return true if successful, false otherwise
     */
    public boolean executeUpdate(String sql, Object... params) {
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i + 1, params[i]);
            }

            pstmt.executeUpdate();
            logger.debug("Query executed successfully: {}", sql);
            return true;
        } catch (SQLException e) {
            logger.error("Error executing update query: {}", sql, e);
            return false;
        }
    }

    /**
     * Test database connection
     * @return true if connection is successful, false otherwise
     */
    public boolean testConnection() {
        try (Connection conn = ConnectionPool.getConnection()) {
            if (conn.isValid(2)) {
                logger.info("Database connection test successful");
                return true;
            }
        } catch (SQLException e) {
            logger.error("Database connection test failed", e);
        }
        return false;
    }
}
