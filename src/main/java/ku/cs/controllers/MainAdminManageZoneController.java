package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.Datasource;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;

import java.io.IOException;
import java.util.ArrayList;

public class MainAdminManageZoneController {
    @FXML private Label usernameLabel;
    @FXML private ScrollPane zoneScrollPane;
    @FXML private Label newZoneErrorLabel;
    @FXML private TextField newZoneTextField;
    @FXML private StackPane newZoneDialog;
    @FXML private Circle profileCircle;
    @FXML private TextField nameFilterTextField;
    @FXML private Label totalZonesLabel;

    @FXML private StackPane rootPane;


    private Datasource<LockerZoneList> datasourceLockerZoneList;
    private LockerZoneList lockerZoneList;

    private LoginSession loginSession;

    @FXML
    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        usernameLabel.setText(loginSession.getCurrentUsername());
        loadPersonalSetting();
        displayProfileImage();

        datasourceLockerZoneList = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = datasourceLockerZoneList.readData();


        newZoneErrorLabel.setText("");
        totalZonesLabel.setText(String.valueOf(lockerZoneList.getZoneList().size()));
        showGrid(lockerZoneList.getZoneList());

        nameFilterTextField.textProperty().addListener((obs, oldText, newText) -> {
            showGrid(lockerZoneList.filterZoneByName(newText));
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


    private void showGrid(ArrayList<LockerZone> zones) {
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(5);
            vBox.setPadding(new Insets(10,10,10,10));

            for (LockerZone zone : zones) {
                FXComponent.addTo(vBox, "zone-component", zone);
            }

            zoneScrollPane.setContent(vBox);
            zoneScrollPane.setFitToWidth(true);
            zoneScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            zoneScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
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

    @FXML protected void onManageUser() {
        try{
            FXRouter.goTo("main-admin-manage-accounts");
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

    @FXML protected void onAddZone() {
        newZoneDialog.setVisible(true);

    }

    @FXML protected void newZoneCancel() {
        newZoneErrorLabel.setText("");
        newZoneDialog.setVisible(false);
    }



    private boolean inputValidation() {

        if (newZoneTextField.getText().equals("")) {
            newZoneErrorLabel.setText("Please enter the new zone name.");
            return false;
        } else if (lockerZoneList.findZoneByName(newZoneTextField.getText()) != null) {
            newZoneErrorLabel.setText("This zone already exists.");
            return false;
        } else if (newZoneTextField.getText().trim().length() > 30) {
            newZoneErrorLabel.setText("Name must be 30 characters or fewer.");
            return false;
        }

        return true;
    }


    @FXML protected void newZoneConfirm() {

        if (inputValidation()) {
            newZoneErrorLabel.setText("");
            lockerZoneList.addZone(newZoneTextField.getText().trim());
            datasourceLockerZoneList.writeData(lockerZoneList);
            showGrid(lockerZoneList.getZoneList());
            newZoneDialog.setVisible(false);
        }

    }

    @FXML protected void onSettingButton() {
        try {
            FXRouter.goTo("settings", "main-admin-manage-zone");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
