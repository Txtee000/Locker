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

public class MainAdminManageAccountsController {
    @FXML private Label usernameLabel;
    @FXML private ScrollPane accountListScrollPane;
    @FXML private TextField nameFilterTextField;
    @FXML private ComboBox<String> roleComboBox;
    @FXML private Circle profileCircle;
    @FXML private StackPane rootPane;

    @FXML private Label totalAccountsLabel;
    @FXML private Label adminLabel;
    @FXML private Label staffLabel;
    @FXML private Label userLabel;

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

        totalAccountsLabel.setText(String.valueOf(accountList.getTotalAccounts()));
        adminLabel.setText(String.valueOf(accountList.filterByNameAndRole("","admin").size()));
        staffLabel.setText(String.valueOf(accountList.filterByNameAndRole("","staff").size()));
        userLabel.setText(String.valueOf(accountList.filterByNameAndRole("","user").size()));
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

        if (setting != null) {
            rootPane.getStylesheets().removeIf(s -> s.contains("theme/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/theme/"+ setting.getTheme() +".css").toExternalForm());

            rootPane.getStylesheets().removeIf(s -> s.contains("fontSize/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontSize/"+ setting.getFontSize() +".css").toExternalForm());

            rootPane.getStylesheets().removeIf(s -> s.contains("fontStyle/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontStyle/"+ setting.getFontStyle() +".css").toExternalForm());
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
            FXRouter.goTo("settings", "main-admin-manage-accounts");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
