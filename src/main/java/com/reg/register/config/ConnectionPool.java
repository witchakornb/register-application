package com.reg.register.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Database connection pool manager using HikariCP
 * Provides efficient connection reuse and management
 */
public class ConnectionPool {
    private static final Logger logger = LoggerFactory.getLogger(ConnectionPool.class);
    private static HikariDataSource dataSource;
    private static final Object lock = new Object();

    /**
     * Initialize the connection pool (call once at application startup)
     */
    public static void initialize() {
        synchronized (lock) {
            if (dataSource == null) {
                try {
                    HikariConfig config = new HikariConfig();
                    config.setJdbcUrl(DatabaseConfig.getJdbcUrl());
                    config.setUsername(DatabaseConfig.getUsername());
                    config.setPassword(DatabaseConfig.getPassword());
                    config.setMaximumPoolSize(10);
                    config.setMinimumIdle(2);
                    config.setConnectionTimeout(20000);
                    config.setIdleTimeout(300000);
                    config.setMaxLifetime(1200000);
                    config.setAutoCommit(true);
                    config.setPoolName("Register-HikariPool");

                    dataSource = new HikariDataSource(config);
                    logger.info("Database connection pool initialized successfully");
                } catch (Exception e) {
                    logger.error("Failed to initialize connection pool", e);
                    throw new RuntimeException("Database connection pool initialization failed", e);
                }
            }
        }
    }

    /**
     * Get a connection from the pool
     * @return Connection object
     * @throws SQLException if connection cannot be obtained
     */
    public static Connection getConnection() throws SQLException {
        if (dataSource == null) {
            initialize();
        }
        return dataSource.getConnection();
    }

    /**
     * Close the connection pool (call at application shutdown)
     */
    public static void shutdown() {
        synchronized (lock) {
            if (dataSource != null && !dataSource.isClosed()) {
                dataSource.close();
                logger.info("Database connection pool closed");
            }
        }
    }

    /**
     * Check if pool is initialized
     */
    public static boolean isInitialized() {
        return dataSource != null && !dataSource.isClosed();
    }
}
