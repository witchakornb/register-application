package com.reg.register;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import com.reg.register.dao.CourseDAO;
import com.reg.register.dao.FacultyDAO;
import com.reg.register.dao.impl.CourseDAOImpl;
import com.reg.register.dao.impl.FacultyDAOImpl;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class AddCourseController implements Initializable {
    private Stage stage = new Stage();
    private FXMLLoader loader;
    private Scene scene;
    
    private CourseDAO courseDAO = new CourseDAOImpl();
    private FacultyDAO facultyDAO = new FacultyDAOImpl();
    
    private User admin;
    @FXML
    private TextField ID_course;
    @FXML
    private TextField thai_name;
    @FXML
    private TextField eng_name;
    @FXML
    private Button Back;
    @FXML
    private Button cancel;
    @FXML
    private Button submit;
    @FXML
    private Label label;
    @FXML
    private ComboBox<String> stringComboBox = new ComboBox<>();
    private ObservableList<String> list = FXCollections.observableArrayList();
    public void setUser(User user) {
        this.admin = user;
    }
    private String belong01;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            list = facultyDAO.findAllNames();
            stringComboBox.setItems(list);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    @FXML
    protected void onBackButton() throws IOException {
        loader = new FXMLLoader(getClass().getResource("table-view.fxml"));
        scene = new Scene(loader.load(), 1280, 720);
        stage.setTitle("register application");
        stage.setScene(scene);
        stage.show();
        AdminController adminController = loader.getController();
        adminController.setAdmin(admin);
        Stage stage1 = (Stage) Back.getScene().getWindow();
        stage1.close();
    }
    @FXML
    protected void onButtonSubmit() {
        if (!ID_course.getText().isEmpty() && !thai_name.getText().isEmpty() && !eng_name.getText().isEmpty() && belong01 != null) {
            Course newCourse = new Course(
                null,
                ID_course.getText(),
                thai_name.getText(),
                eng_name.getText(),
                belong01
            );
            try {
                courseDAO.insert(newCourse);
                onButtonCancel();
            } catch (SQLException e) {
                e.printStackTrace();
                label.setText("Error: Could not add course to database.");
            }
        } else {
            label.setText("Error Please fill out all information.");
        }
    }
    @FXML
    protected void onButtonCancel(){
        ID_course.clear();
        thai_name.clear();
        eng_name.clear();
        stringComboBox.cancelEdit();
    }
    @FXML
    public void ComboBoxSelectionRole(ActionEvent event) {
        ComboBox<String> comboBox = (ComboBox<String>) event.getSource();
        belong01 = comboBox.getSelectionModel().getSelectedItem();
    }
}
