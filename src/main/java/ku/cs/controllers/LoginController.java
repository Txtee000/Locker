package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import ku.cs.models.Authentication;
import ku.cs.models.AuthenticationList;
import ku.cs.models.Staff;
import ku.cs.models.StaffList;
import ku.cs.services.AuthenticationListFileDatasource;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.StaffListDatasource;

import java.io.IOException;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private TextField passwordField;
    @FXML private Label errorUsername;
    @FXML private Label errorPassword;

    private AuthenticationList authentications;
    private Datasource<AuthenticationList> datasource;
    private Datasource<StaffList> datasourceStaff;
    private StaffList staffList;

    @FXML
    public void initialize() {
        datasource = new AuthenticationListFileDatasource("authentications.json");
        authentications = datasource.readData();
        datasourceStaff = new StaffListDatasource("staff-list.json");
        staffList = datasourceStaff.readData();
        errorUsername.setText("");
        errorPassword.setText("");
    }

    @FXML
    protected void onLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.equals("") || authentications.loginAuthentication(username, password) != -1){
            errorUsername.setText("ชื่อบัญชีผู้ใช้ไม่ถูกต้อง");
        } else {
            errorUsername.setText("");
        }

        if (password.equals("") || authentications.loginAuthentication(username, password) != 1) {
            errorPassword.setText("รหัสผ่านไม่ถูกต้อง");
        } else {
            errorPassword.setText("");
        }

        if (authentications.loginAuthentication(username, password) == 1) {
            String role = authentications.login(username, password);
            datasource.writeData(authentications);
            Authentication.currentUsername = username;

            if (role.equals("admin")) {
                try {
                    FXRouter.goTo("main-admin-manage-user");
                } catch (IOException e) {
                    throw new RuntimeException();
                }
            } else if (role.equals("staff")) {
                Staff staff = staffList.findStaffListByUsername(Authentication.currentUsername);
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
