package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import ku.cs.models.Authentication;
import ku.cs.models.AuthenticationList;
import ku.cs.services.AuthenticationListFileDatasource;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private TextField passwordField;
    @FXML private Label errorUsername;
    @FXML private Label errorPassword;

    private AuthenticationList authentications;

    @FXML
    public void initialize() {
        AuthenticationListFileDatasource datasource = new AuthenticationListFileDatasource("authentication.csv");
        authentications = datasource.readData();
        errorUsername.setText("");
        errorPassword.setText("");
    }

    @FXML
    protected void onLogin() {
        if (usernameField.getText().equals("") || !authentications.usernameAuthentication(usernameField.getText())) {
            errorUsername.setText("ชื่อบัญชีผู้ใช้ไม่ถูกต้อง");
        } else {
            errorUsername.setText("");
        }

        if (passwordField.getText().equals("") || !authentications.passwordAuthentication(passwordField.getText())) {
            errorPassword.setText("รหัสผ่านไม่ถูกต้อง");
        } else {
            errorPassword.setText("");
        }

        if (authentications.usernameAuthentication(usernameField.getText()) && authentications.passwordAuthentication(passwordField.getText())) {
            String role = authentications.login(usernameField.getText(), passwordField.getText());

            if (role.equals("admin")) {
                try {
                    Authentication.currentUsername = usernameField.getText();
                    FXRouter.goTo("main-admin-manage-user");
                } catch (IOException e) {
                    throw new RuntimeException();
                }
            } else if (role.equals("staff")) {
                try {
                    Authentication.currentUsername = usernameField.getText();
                    FXRouter.goTo("login-staff");
                } catch (IOException e) {
                    throw new RuntimeException();
                }
            } else if (role.equals("user")) {
                try {
                    Authentication.currentUsername = usernameField.getText();
                    FXRouter.goTo("main-user-zone");
                } catch (IOException e) {
                    throw new RuntimeException();
                }
            }
        }

    }

    @FXML protected void onDebug() {
        try {
            FXRouter.goTo("debug");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }


    @FXML protected void loginAdmin() { // must remove on final version
        try {
            FXRouter.goTo("main-admin-manage-user");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }

    @FXML protected void loginStaff() { // must remove on final version
        try {
            FXRouter.goTo("login-staff");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }

    @FXML protected void loginUser() { // must remove on final version
        try {
            FXRouter.goTo("main-user-zone");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }

    @FXML protected void registerButton() {
        try {
            FXRouter.goTo("register");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }

    @FXML protected void onCreditButton() {
        try {
            FXRouter.goTo("credit");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }
}
