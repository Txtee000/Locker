package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import ku.cs.models.Account;
import ku.cs.models.AccountList;
import ku.cs.models.Authentication;
import ku.cs.models.Staff;
import ku.cs.services.AccountListDataSource;
import ku.cs.services.Datasource;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class MainAdminManageStaffController {
    @FXML private Label usernameLabel;
    @FXML private ScrollPane staffListScrollPane;

    Datasource<AccountList> datasourceAccount;
    AccountList accountList;

    @FXML
    public void initialize() {

        usernameLabel.setText(Authentication.currentUsername);

        datasourceAccount = new AccountListDataSource("account-list.json");
        accountList = datasourceAccount.readData();

        showGrid(accountList.getStaffList());
    }

    private void showGrid(ArrayList<Staff> staffs) {
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            vBox.setPadding(new Insets(10,10,10,10));


            for (Staff staff : staffs) {
                FXComponent.addTo(vBox, "staff-component", staff);
            }

            staffListScrollPane.setContent(vBox);
            staffListScrollPane.setFitToWidth(true);
            staffListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            staffListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }




    @FXML protected void onBackButton() {
        try{
            FXRouter.goTo("login");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onManageZone() {
        try{
            FXRouter.goTo("main-admin-manage-zone");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onManageUser() {
        try {
            FXRouter.goTo("main-admin-manage-user");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onAddStaff() {
        try {
            FXRouter.goTo("admin-add-staff");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onSettingButton() {
        try {
            FXRouter.goTo("settings", "main-admin-manage-staff");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
