package ku.cs.controllers;

import jakarta.json.Json;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.json.bind.JsonbConfig;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.*;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;

public class LoginController {
    @FXML private TextField usernameTextField;
    @FXML private TextField passwordTextField;
    @FXML private PasswordField passwordPwField;
    @FXML private ToggleButton passwordToggle;
    @FXML private Label usernameError;
    @FXML private Label passwordError;
    @FXML private Label error;

    private Datasource<AccountList> datasourceAccount;
    private AccountList accountList;
    private Datasource<LockerZoneList> datasourceLockerZone;
    private LockerZoneList lockerZoneList;
    private Datasource<RequestList> datasourceRequest;
    private RequestList requestList;
    private LoginSession loginSession;

    @FXML
    public void initialize() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime now = LocalDateTime.now();
        loginSession = LoginSession.getLoginSession();
        datasourceLockerZone = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = datasourceLockerZone.readData();
        datasourceRequest = new RequestListFileDatasource("request-list.json");
        requestList = datasourceRequest.readData();
        datasourceAccount = new AccountListDataSource("account-list.json");
        accountList = datasourceAccount.readData();
        checkExpireRequest(now,formatter);
        checkExpireLockerZoneList(now,formatter);
        passwordTextField.textProperty().bindBidirectional(passwordPwField.textProperty());
        passwordTextField.setVisible(false);
        passwordTextField.setManaged(false);
        passwordToggle.selectedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                passwordTextField.setVisible(true);
                passwordTextField.setManaged(true);

                passwordPwField.setVisible(false);
                passwordPwField.setManaged(false);

                String imagePath = getClass().getResource("/images/eye-off-line.png").toExternalForm();
                passwordToggle.setStyle("-fx-graphic: url('"+ imagePath +"');");
            } else {
                passwordPwField.setVisible(true);
                passwordPwField.setManaged(true);

                passwordTextField.setVisible(false);
                passwordTextField.setManaged(false);

                String imagePath = getClass().getResource("/images/eye-line.png").toExternalForm();
                passwordToggle.setStyle("-fx-graphic: url('"+ imagePath +"');");
            }
        });



        usernameError.setText("");
        passwordError.setText("");
        error.setText("");
    }

    private void checkExpireRequest(LocalDateTime now, DateTimeFormatter formatter) {
        boolean isExpire = requestList.expireOverdueRequests(now, formatter);
        if(isExpire){
            datasourceRequest.writeData(requestList);
        }
    }

    private void checkExpireLockerZoneList(LocalDateTime now, DateTimeFormatter formatter) {
        boolean isExpire = lockerZoneList.resetExpiredLockerAllZones(now, formatter);
        if(isExpire){
            datasourceLockerZone.writeData(lockerZoneList);
        }
    }
    @FXML
    protected void onLogin() {
        String username = usernameTextField.getText();
        String password = passwordTextField.getText();
        error.setText("");
        error.setText("");
        error.setText("");

        if (username.equals("") || accountList.findAccountByUsername(username) == null) {
            usernameError.setText("Invalid username. Please try again.");
            return;
        } else {
            usernameError.setText("");
        }

        if (password.equals("") || !accountList.findAccountByUsername(username).getAuthentication().checkPassword(password)) {
            passwordError.setText("Incorrect password. Please try again.");
            return;
        } else {
            passwordError.setText("");
        }

        if (accountList.loginValidate(username,  password)) {
            Account account = accountList.findAccountByUsername(username);
            loginSession.setLoginSession(account);
            String role = accountList.findAccountByUsername(username).getRole();
            datasourceAccount.writeData(accountList);


            if (role.equals("admin")) {
                try {
                    FXRouter.goTo("main-admin-manage-accounts");
                } catch (IOException e) {
                    throw new RuntimeException();
                }
            } else if (role.equals("staff")) {
                Staff staff = (Staff) account;
                try {
                    if (!staff.getAuthentication().getIsDefaultPassword()){
                        FXRouter.goTo("main-staff-manage-locker");
                    }
                    else{
                        FXRouter.goTo("login-staff");
                    }
                } catch (IOException e) {
                    throw new RuntimeException();
                }
            } else if (role.equals("user")) {
                try {
                    FXRouter.goTo("main-user-zone");
                } catch (IOException e) {
                    System.out.println(e);
                }
            }
        } else {
                error.setText("This account is currently disabled.");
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

