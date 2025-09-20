package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.ArrayList;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private TextField passwordField;
    @FXML private Label errorUsername;
    @FXML private Label errorPassword;
    @FXML private Label error;

    private Datasource<AccountList> datasourceAccount;
    private AccountList accountList;

    @FXML
    public void initialize() {

        datasourceAccount = new AccountListDataSource("account-list.json");
        accountList = datasourceAccount.readData();

        errorUsername.setText("");
        errorPassword.setText("");
        error.setText("");
    }

    @FXML
    protected void onLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        errorUsername.setText("");
        errorPassword.setText("");
        error.setText("");

        if (username.equals("") || accountList.findAccountByUsername(username) == null) {
            errorUsername.setText("ชื่อบัญชีผู้ใช้ไม่ถูกต้อง");
            return;
        } else {
            errorUsername.setText("");
        }

        if (password.equals("") || !accountList.findAccountByUsername(username).getAuthentication().checkPassword(password)) {
            errorPassword.setText("รหัสผ่านไม่ถูกต้อง");
            return;
        } else {
            errorPassword.setText("");
        }

        AuthenticationService authService = new AuthenticationService(accountList);
        if (authService.loginValidate(username,  password)) {
            Account account = accountList.findAccountByUsername(username);

            String role = accountList.findAccountByUsername(username).getRole();
            datasourceAccount.writeData(accountList);
            Authentication.currentUsername = username;

            if (role.equals("admin")) {
                try {
                    FXRouter.goTo("main-admin-manage-user");
                } catch (IOException e) {
                    throw new RuntimeException();
                }
            } else if (role.equals("staff")) {
                Staff staff = (Staff) account;
                try {
                    if (!staff.getFirstTimeLogin()){
                        FXRouter.goTo("main-staff-manage-locker");
                    }
                    else{
                        System.out.println(staff.getFirstTimeLogin());
                        FXRouter.goTo("login-staff");
                    }
                } catch (IOException e) {
                    throw new RuntimeException();
                }
            } else if (role.equals("user")) {
                try {
                    FXRouter.goTo("main-user-zone");
                } catch (IOException e) {
                    throw new RuntimeException();
                }
            }
        } else {
                error.setText("บัญชีของคุณถูกระงับการใช้งาน");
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

