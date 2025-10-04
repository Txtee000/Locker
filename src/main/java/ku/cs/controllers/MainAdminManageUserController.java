package ku.cs.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class MainAdminManageUserController {
    @FXML private Label usernameLabel;
    @FXML private ScrollPane accountListScrollPane;
    @FXML private TextField nameFilterTextField;
    @FXML private ChoiceBox<String> roleChoiceBox;

    private Datasource<AccountList> datasourceAccount;
    private AccountList accountList;
    private String currentNameSearch;

    private LoginSession loginSession;

    @FXML
    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        usernameLabel.setText(loginSession.getCurrentUsername());
        datasourceAccount = new AccountListDataSource("account-list.json");
        accountList = datasourceAccount.readData();

        showGrid(accountList.getAccountList());

        currentNameSearch = nameFilterTextField.getText();
        setupRoleChoiceBox();
        roleChoiceBox.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    if (nameFilterTextField.getText().isEmpty()) {
                        showGrid(accountList.filterByNameAndRole("", newVal));
                    } else {
                        showGrid(accountList.filterByNameAndRole(currentNameSearch, newVal));
                    }

                });

        nameFilterTextField.textProperty().addListener((obs, oldText, newText) -> {
            currentNameSearch = newText;
            showGrid(accountList.filterByNameAndRole(newText, roleChoiceBox.getValue()));
        });

    }

    private void showGrid(ArrayList<Account> accounts) {
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            vBox.setPadding(new Insets(10,10,10,10));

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

    private void setupRoleChoiceBox() {
        ObservableList<String> roles = FXCollections.observableArrayList(
                "all","admin","staff","user"
        );
        roleChoiceBox.setItems(roles);
        roleChoiceBox.setValue(roles.get(0));

    }


    @FXML protected void onBackButton() {
        try{
            loginSession.removeLoginSession();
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
