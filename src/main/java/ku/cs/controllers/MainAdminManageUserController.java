package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class MainAdminManageUserController {
    @FXML private Label usernameLabel;
    @FXML private ScrollPane accountListScrollPane;

    private Datasource<AccountList> datasourceAccount;

    @FXML
    public void initialize() {
        usernameLabel.setText(Authentication.currentUsername);
        datasourceAccount = new AccountListDataSource("account-list.json");
        AccountList accountList = datasourceAccount.readData();

        showGrid(accountList);
    }

    private void showGrid(AccountList accountList) {
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            vBox.setPadding(new Insets(10,10,10,10));

            ArrayList<Account> accounts = accountList.getAccountList();
            Collections.sort(accounts);

            for (Account account : accounts.reversed()) {
                FXComponent.addTo(vBox, "account-component", account);
            }

            accountListScrollPane.setContent(vBox);
            accountListScrollPane.setFitToWidth(true);
            accountListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            accountListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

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

    @FXML protected void onManageStaff() {
        try{
            FXRouter.goTo("main-admin-manage-staff");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onSettingButton() {
        try {
            FXRouter.goTo("settings", "main-admin-manage-user");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
