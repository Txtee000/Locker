package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import ku.cs.models.Authentication;
import ku.cs.models.AuthenticationList;
import ku.cs.models.Staff;
import ku.cs.models.StaffList;
import ku.cs.services.AuthenticationListFileDatasource;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.StaffListDatasource;

import java.io.IOException;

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

    @FXML
    public void initialize() {
        datasource = new AuthenticationListFileDatasource("authentications.json");
        authentications = datasource.readData();
        showAuthentication(authentications);

        // Staff
        staffListDatasource = new StaffListDatasource("staff-list.json");
        staffList = staffListDatasource.readData();
        showStaffList(staffList);
    }

    protected void showAuthentication(AuthenticationList authentication) {
        authenticationListView.getItems().clear();
        authenticationListView.getItems().addAll(authentication.getAuthenticationList());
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

    @FXML
    protected void onBack() {
        try {
            FXRouter.goTo("login");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }
}
