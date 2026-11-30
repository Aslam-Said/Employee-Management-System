package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import model.EmployeeAndDepartment.*;
import model.Manager.Manager;

import java.io.IOException;

public class LoginController {

    @FXML private TextField Username;
    @FXML private PasswordField Password;
    @FXML private Label errorlabel;
    private Manager manager;
    public void Login() throws IOException {
        manager=Manager.getInstance();
        String name= Username.getText();
        String pass=Password.getText();

        Boolean check=manager.loginButtonAction(name,pass);

    }
}