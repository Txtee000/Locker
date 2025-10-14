package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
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
    @FXML private StackPane rootPane;

    @FXML private Circle profileCircle;

    @FXML private TextField nameFilterTextField;

    private Datasource<AccountList> datasourceAccount;
    private AccountList accountList;

    private LoginSession loginSession;

    @FXML
    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        usernameLabel.setText(loginSession.getCurrentUsername());
        loadPersonalSetting();
        displayProfileImage();

        datasourceAccount = new AccountListDataSource("account-list.json");
        accountList = datasourceAccount.readData();

        showGrid(accountList.filterByNameAndRole("","staff"));

        nameFilterTextField.textProperty().addListener((obs, oldText, newText) -> {
            showGrid(accountList.filterByNameAndRole(newText,"staff"));
        });
    }

    private void displayProfileImage() {
        profileCircle.setFill(new ImagePattern(loginSession.getCurrentAccount().getProfileImage()));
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

    private void showGrid(ArrayList<Account> staffs) {
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(5);
            vBox.setPadding(new Insets(10,10,10,10));


            for (Account staff : staffs) {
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

    @FXML protected void onManageUser() {
        try {
            FXRouter.goTo("main-admin-manage-accounts");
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
