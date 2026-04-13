module com.reg.register {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.mariadb.jdbc;
    requires com.zaxxer.hikari;
    requires org.slf4j;
    requires jbcrypt;

    opens com.reg.register to javafx.fxml;
    opens com.reg.register.config to javafx.fxml;
    opens com.reg.register.dao to javafx.fxml;
    opens com.reg.register.dao.impl to javafx.fxml;
    exports com.reg.register;
    exports com.reg.register.config;
    exports com.reg.register.dao;
    exports com.reg.register.dao.impl;
}