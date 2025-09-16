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

    private AuthenticationList authentications;
    private Datasource<AuthenticationList> datasourceAuthentication;
    private Datasource<StaffList> datasourceStaff;
    private Datasource<AccountList> datasourceAdmin;
    private Datasource<UserList> datasourceUser;
    private StaffList staffList;
    private AccountList accountList;

    @FXML
    public void initialize() {
        datasourceAuthentication = new AuthenticationListFileDatasource("authentications.json");
        authentications = datasourceAuthentication.readData();
        datasourceStaff = new StaffListFileDatasource("staff-list.json");
        staffList = datasourceStaff.readData();
        datasourceAdmin = new AdminListFileDatasource("admin-list.json");
        datasourceUser = new UserListFileDatasource("data/accounts","user-list.json");

        accountList = datasourceAdmin.readData();
        UserList userList = datasourceUser.readData();

        ArrayList<Account> accounts = new ArrayList<>();
        accounts.addAll(accountList.getAccountList());
        accounts.addAll(staffList.getStaffList());
        accounts.addAll(userList.getUserList());

        accountList.setNewList(accounts);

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

        if (username.equals("") || authentications.loginAuthentication(username, password) == 0){
            errorUsername.setText("ชื่อบัญชีผู้ใช้ไม่ถูกต้อง");
            return;
        } else {
            errorUsername.setText("");
        }

        if (password.equals("") || authentications.loginAuthentication(username, password) == -1) {
            errorPassword.setText("รหัสผ่านไม่ถูกต้อง");
            return;
        } else {
            errorPassword.setText("");
        }


        if (authentications.loginAuthentication(username, password) == 1) {
            Account account = accountList.findAccountByUsername(username);
            if (!account.getAccountStatus()) {
                error.setText("บัญชีของคุณถูกระงับการใช้งาน");
                return;
            }

            String role = authentications.login(username, password);
            datasourceAuthentication.writeData(authentications);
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
