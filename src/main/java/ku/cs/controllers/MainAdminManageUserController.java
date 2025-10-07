package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class MainAdminManageUserController {
    @FXML private Label usernameLabel;
    @FXML private ScrollPane accountListScrollPane;
    @FXML private TextField nameFilterTextField;
    @FXML private ComboBox<String> roleComboBox;
    @FXML private Circle profileCircle;
    @FXML private StackPane rootPane;

    private Datasource<AccountList> datasourceAccount;
    private AccountList accountList;
    private String currentNameSearch;

    private LoginSession loginSession;

    @FXML
    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        usernameLabel.setText(loginSession.getCurrentUsername());

        displayProfileImage();
        loadPersonalSetting();
        datasourceAccount = new AccountListDataSource("account-list.json");
        accountList = datasourceAccount.readData();

        showGrid(accountList.getAccountList());

        currentNameSearch = nameFilterTextField.getText();
        setupRoleComboBox();

        nameFilterTextField.textProperty().addListener((obs, oldText, newText) -> {
            currentNameSearch = newText;
            showGrid(accountList.filterByNameAndRole(newText, roleComboBox.getValue()));
        });

    }

    private void displayProfileImage() {
        profileCircle.setFill(new ImagePattern(loginSession.getCurrentAccount().getProfileImage()));
    }

    private void showGrid(ArrayList<Account> accounts) {
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(5);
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

    private void setupRoleComboBox() {
        roleComboBox.getItems().addAll("all","admin","staff","user");
        roleComboBox.setValue("all");
        roleComboBox.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    if (nameFilterTextField.getText().isEmpty()) {
                        showGrid(accountList.filterByNameAndRole("", newVal));
                    } else {
                        showGrid(accountList.filterByNameAndRole(currentNameSearch, newVal));
                    }

        });
    }

    private void loadPersonalSetting() {
        Setting setting = loginSession.getCurrentAccount().getSetting();

        rootPane.getStylesheets().removeIf(s -> s.contains("fontSize"));
        switch (setting.getFontSize()) {
            case "small" -> rootPane.getStylesheets().add(getClass().getResource("/css/fontSize/small.css").toExternalForm());
            case "medium" -> rootPane.getStylesheets().add(getClass().getResource("/css/fontSize/medium.css").toExternalForm());
            case "large" -> rootPane.getStylesheets().add(getClass().getResource("/css/fontSize/large.css").toExternalForm());
        }


        rootPane.getStylesheets().removeIf(s -> s.contains("fontStyle"));
        switch(setting.getFontStyle()) {
            case "Prompt" -> rootPane.getStylesheets().add(getClass().getResource("/css/fontStyle/prompt.css").toExternalForm());
            case "Sarabun" -> rootPane.getStylesheets().add(getClass().getResource("/css/fontStyle/sarabun.css").toExternalForm());
        }
    }

    @FXML protected void onLogoutButton() {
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
