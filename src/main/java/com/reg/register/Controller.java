package com.reg.register;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.sql.SQLException;

import com.reg.register.dao.UserDAO;
import com.reg.register.dao.impl.UserDAOImpl;

public class Controller {
    @FXML
    private Label welcomeText;
    @FXML
    private TextField username;
    @FXML
    private PasswordField password;
    @FXML
    private Button cancel;
    @FXML
    private Button submit;
    FXMLLoader loader;
    Scene scene;
    Stage stage = new Stage();
    
    private UserDAO userDAO = new UserDAOImpl();

    @FXML
    private void cancel(ActionEvent actionEvent) {
        Stage stage = (Stage) cancel.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void setSubmit(ActionEvent actionEvent) throws IOException {
        String user_id = username.getText();
        String pass = password.getText();

        if (user_id.isEmpty() || pass.isEmpty()) {
            welcomeText.setText("Please enter username and password");
            return;
        }

        try {
            User loggedInUser = userDAO.findByStudentId(user_id);

            if (loggedInUser != null) {
                String hashedPassword = loggedInUser.getPassword();

                // Check if password matches (BCrypt)
                boolean passwordMatch = false;
                try {
                    passwordMatch = BCrypt.checkpw(pass, hashedPassword);
                } catch (Exception e) {
                    // Fallback for plain text if migration is not yet done
                    passwordMatch = pass.equals(hashedPassword);
                }

                if (passwordMatch) {
                    if (loggedInUser.getRole().equalsIgnoreCase("Admin")) {
                        loader = new FXMLLoader(getClass().getResource("table-view.fxml"));
                        scene = new Scene(loader.load(), 1280, 720);
                        AdminController adminController = loader.getController();
                        adminController.setAdmin(loggedInUser);
                    } else {
                        loader = new FXMLLoader(getClass().getResource("Home_user.fxml"));
                        scene = new Scene(loader.load(), 1280, 720);
                        HomeController homeController = loader.getController();
                        homeController.setDate(loggedInUser);
                    }

                    stage.setTitle("register application");
                    stage.setScene(scene);
                    stage.show();

                    Stage currentStage = (Stage) submit.getScene().getWindow();
                    currentStage.close();
                    return;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            welcomeText.setText("Database error occurred");
            return;
        }

        welcomeText.setText("invalid username or password");
    }
}