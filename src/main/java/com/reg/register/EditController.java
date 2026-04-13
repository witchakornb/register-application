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

import com.reg.register.dao.DepartmentDAO;
import com.reg.register.dao.UserDAO;
import com.reg.register.dao.impl.DepartmentDAOImpl;
import com.reg.register.dao.impl.UserDAOImpl;

import java.io.IOException;
import java.sql.SQLException;

public class EditController {
    private UserDAO userDAO = new UserDAOImpl();
    private DepartmentDAO departmentDAO = new DepartmentDAOImpl();
    
    FXMLLoader loader;
    Scene scene;
    Stage stage = new Stage();
    private ObservableList<String> department = FXCollections.observableArrayList();
    private ObservableList<String> gender = FXCollections.observableArrayList();
    private ObservableList<String> role = FXCollections.observableArrayList();
    private User admin, user;
    @FXML
    private Button Back;
    @FXML
    private Button submit;
    @FXML
    private Button cancel;
    @FXML
    private Label label;
    @FXML
    private TextField student_ID, firstname, lastname, password, phone;
    @FXML
    private ComboBox genderCombo, departmentsCombo, roleCombo;
    @FXML
    private TextArea address;
    private String s_departments;
    private String s_gender;
    private String s_role;
    public void onButtonSubmit(ActionEvent actionEvent) {
        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmationAlert.setTitle("Confirmation Alert");
        confirmationAlert.setHeaderText("Are you sure?");
        confirmationAlert.setContentText("Do you want to Edit account " + user.getStu_id());
        ButtonType okButton = new ButtonType("OK");
        ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        confirmationAlert.getButtonTypes().setAll(okButton, cancelButton);

        confirmationAlert.showAndWait().ifPresent(response -> {
            if (response == okButton) {
                try {
                    String passToStore = password.getText();
                    // Hash only if it changed AND doesn't look like a BCrypt hash
                    if (!passToStore.equals(user.getPassword()) || !passToStore.startsWith("$2a$")) {
                        passToStore = BCrypt.hashpw(passToStore, BCrypt.gensalt());
                    }

                    User updatedUser = new User(
                        user.getID(),
                        student_ID.getText(),
                        firstname.getText(),
                        lastname.getText(),
                        passToStore,
                        s_gender != null ? s_gender : user.getGender(),
                        address.getText(),
                        phone.getText(),
                        s_departments != null ? s_departments : user.getDepartment(),
                        s_role != null ? s_role : user.getRole()
                    );

                    userDAO.update(updatedUser);
                    onBackButton(actionEvent);
                } catch (SQLException | IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void onButtonCancel(ActionEvent actionEvent) throws IOException {
        onBackButton(actionEvent);
    }
    public void initialize() {
        gender.add("Female");
        gender.add("Male");
        role.add("Admin");
        role.add("student");
        genderCombo.setItems(gender);
        
        try {
            department = departmentDAO.findAllNames();
            departmentsCombo.setItems(department);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        roleCombo.setItems(role);
    }
    @FXML
    public void ComboBoxSelectionDepartments(ActionEvent event) {
        ComboBox<String> comboBox = (ComboBox<String>) event.getSource();
        s_departments = comboBox.getSelectionModel().getSelectedItem();
    }
    @FXML
    public void ComboBoxSelectionGender(ActionEvent event) {
        ComboBox<String> comboBox = (ComboBox<String>) event.getSource();
        s_gender = comboBox.getSelectionModel().getSelectedItem();
    }
    @FXML
    public void ComboBoxSelectionRole(ActionEvent event) {
        ComboBox<String> comboBox = (ComboBox<String>) event.getSource();
        s_role = comboBox.getSelectionModel().getSelectedItem();
    }

    public void onBackButton(ActionEvent actionEvent) throws IOException {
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
    public void setAdmin(User admin){
        this.admin = admin;
    }
    public void setUserEdit(User user){
        this.user = user;
        setData();
    }
    private void setData(){
        student_ID.setText(user.getStu_id());
        firstname.setText(user.getFirstname());
        lastname.setText(user.getLastname());
        password.setText(user.getPassword());
        phone.setText(user.getPhone());
        address.setText(user.getAddress());
        genderCombo.setValue(user.getGender());
        departmentsCombo.setValue(user.getDepartment());
        roleCombo.setValue(user.getRole());
        student_ID.setDisable(true);
        roleCombo.setDisable(true);
    }
}
