package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class DebugController {
    @FXML private ListView<Authentication> authenticationListView;
    @FXML private TextField usernameAuthField;
    @FXML private TextField passwordAuthField;
    @FXML private TextField roleAuthField;


    @FXML private ListView<Staff> staffListView;
    @FXML private TextField usernameStaffTextField;
    @FXML private TextField firstnameStaffTextField;
    @FXML private TextField lastnameStaffTextField;

    @FXML private ListView<Account> adminListView;
    @FXML private TextField usernameAdminTextField;
    @FXML private TextField firstnameAdminTextField;
    @FXML private TextField lastnameAdminTextField;

    private Datasource<AccountList> datasourceAccount;
    private AccountList accountList;

    @FXML
    public void initialize() {

    }


    @FXML
    protected void onAddAuth() {

    }


    protected void showStaffList() {

    }
    @FXML
    protected void onAddStaff() {

    }

    protected void showAdminList(AccountList admins) {

    }

    @FXML
    protected void onAddAdmin() {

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
