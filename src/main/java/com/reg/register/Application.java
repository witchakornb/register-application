package com.reg.register;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class Application extends javafx.application.Application {
    private static final Logger logger = LoggerFactory.getLogger(Application.class);

    @Override
    public void start(Stage stage) throws IOException {
        // Initialize database connection pool
        ConnectDB.init();

        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1280, 720);
        stage.setTitle("register application");
        stage.initStyle(StageStyle.UNDECORATED);
        stage.setScene(scene);

        // Shutdown database connection pool when window closes
        stage.setOnCloseRequest(e -> {
            logger.info("Application closing, shutting down database...");
            ConnectDB.shutdown();
        });

        stage.show();
        logger.info("Application started successfully");
    }

    public static void main(String[] args) {
        launch();
    }
}