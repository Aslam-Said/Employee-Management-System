package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import model.EmployeeAndDepartment.*;
import model.Manager.Manager;

import java.io.IOException;
import model.Core.*;
public class LoginController {

    @FXML private TextField Username;
    @FXML private PasswordField Password;
    @FXML private Label errorlabel;
    private Manager manager;
    @FXML private Button loginButtton;
    public void Login() throws IOException {
        errorlabel.setVisible(false);
        errorlabel.setManaged(false);
        manager=Manager.getInstance();
        String name= Username.getText();
        String pass=Password.getText();

        Boolean check=manager.loginButtonAction(name,pass);

        if(!check){
            errorlabel.setVisible(true);
            errorlabel.setManaged(true);
        }
        else{
            Parent root= FXMLLoader.load(getClass().getResource("/view/Home.fxml"));
            loginButtton.getScene().setRoot(root);
        }
    }
}