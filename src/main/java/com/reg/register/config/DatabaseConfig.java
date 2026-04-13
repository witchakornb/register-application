package com.reg.register.config;

/**
 * Database configuration management
 * Loads configuration from environment variables or defaults
 */
public class DatabaseConfig {

    private static final String DB_HOST = getEnv("DB_HOST", "localhost");
    private static final int DB_PORT = Integer.parseInt(getEnv("DB_PORT", "3306"));
    private static final String DB_NAME = getEnv("DB_NAME", "reg-system");
    private static final String DB_USER = getEnv("DB_USER", "reguser");
    private static final String DB_PASSWORD = getEnv("DB_PASSWORD", "regpassword");

    public static String getJdbcUrl() {
        return String.format("jdbc:mariadb://%s:%d/%s?autoReconnect=true&useUnicode=true&characterEncoding=utf8mb4", 
                DB_HOST, DB_PORT, DB_NAME);
    }

    public static String getUsername() {
        return DB_USER;
    }

    public static String getPassword() {
        return DB_PASSWORD;
    }

    public static String getHost() {
        return DB_HOST;
    }

    public static int getPort() {
        return DB_PORT;
    }

    public static String getDatabaseName() {
        return DB_NAME;
    }

    private static String getEnv(String key, String defaultValue) {
        String value = System.getenv(key);
        return value != null && !value.isEmpty() ? value : defaultValue;
    }
}
