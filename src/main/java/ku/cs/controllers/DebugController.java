package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DebugController {
    @FXML private ListView<Authentication> authenticationListView;
    @FXML private TextField usernameAuthField;
    @FXML private TextField passwordAuthField;
    @FXML private TextField roleAuthField;

    private AuthenticationList authentications;
    private AuthenticationListFileDatasource datasource;


    @FXML private ListView<Staff> staffListView;
    @FXML private TextField usernameStaffTextField;
    @FXML private TextField firstnameStaffTextField;
    @FXML private TextField lastnameStaffTextField;

    private Datasource<StaffList> staffListDatasource;
    private StaffList staffList;

    @FXML private ListView<Account> adminListView;
    @FXML private TextField usernameAdminTextField;
    @FXML private TextField firstnameAdminTextField;
    @FXML private TextField lastnameAdminTextField;

    private Datasource<AccountList> datasourceAdmin;
    private AccountList adminList;

    @FXML
    public void initialize() {
        datasource = new AuthenticationListFileDatasource("authentications.json");
        authentications = datasource.readData();
        showAuthentication(authentications);

        // Staff
        staffListDatasource = new StaffListDatasource("staff-list.json");
        staffList = staffListDatasource.readData();
        showStaffList(staffList);

        // Admin
        datasourceAdmin = new AdminListFileDatasource("admin-list.json");
        adminList = datasourceAdmin.readData();
        showAdminList(adminList);

    }

    protected void showAuthentication(AuthenticationList authentication) {
        ArrayList<Authentication> authenticationListSort = authentication.getAuthenticationList();
        Collections.sort(authenticationListSort);
        authenticationListView.getItems().clear();
        authenticationListView.getItems().addAll(authenticationListSort.reversed());
    }

    @FXML
    protected void onAddAuth() {
        authentications.addAuthentication(usernameAuthField.getText(), passwordAuthField.getText(), roleAuthField.getText());
        usernameAuthField.clear();
        passwordAuthField.clear();
        roleAuthField.clear();
        datasource.writeData(authentications);
        showAuthentication(authentications);
    }


    protected void showStaffList(StaffList staffs) {
        staffListView.getItems().clear();
        staffListView.getItems().addAll(staffs.getStaffList());
    }
    @FXML
    protected void onAddStaff() {
        staffList.addStaff(usernameStaffTextField.getText(), firstnameStaffTextField.getText(), lastnameStaffTextField.getText(), true);
        usernameStaffTextField.clear();
        firstnameStaffTextField.clear();
        lastnameStaffTextField.clear();
        staffListDatasource.writeData(staffList);
        showStaffList(staffList);
    }

    protected void showAdminList(AccountList admins) {
        adminListView.getItems().clear();
        adminListView.getItems().addAll(admins.getAccountList());
    }

    @FXML
    protected void onAddAdmin() {
        adminList.addAccount(usernameAdminTextField.getText(), firstnameAdminTextField.getText(), lastnameAdminTextField.getText());
        usernameAdminTextField.clear();
        firstnameAdminTextField.clear();
        lastnameAdminTextField.clear();
        datasourceAdmin.writeData(adminList);
        showAdminList(adminList);
    }

    @FXML
    protected void onBack() {
        try {
            FXRouter.goTo("login");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }
}
