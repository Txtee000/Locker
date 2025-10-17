package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.util.ArrayList;
import java.util.Collections;

public class MainStaffManageLockerController {
    @FXML private Label usernameLabel;
    @FXML private ComboBox<String> zoneListComboBox;
    @FXML private ScrollPane lockerListScrollPane;
    @FXML private Label totalLabel;
    @FXML private Label availableLabel;
    @FXML private Label unavailableLabel;
    @FXML private Label maintainLabel;
    @FXML private Circle profileCircle;

    @FXML private HBox rootPane;

    private DataSource<RequestList> requestListDataSource;
    private DataSource<AccountList> accountListDataSource;
    private DataSource<LockerZoneList> lockerZoneListDataSource;
    private AccountList accountList;
    private RequestList requestList;
    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;

    private LoginSession loginSession;

    @FXML
    public void initialize() {
        loginSession = LoginSession.getLoginSession();


        usernameLabel.setText(loginSession.getCurrentUsername());
        loadPersonalSetting();
        accountListDataSource = new AccountListDataSource();
        accountList = accountListDataSource.readData();
        lockerZoneListDataSource = new LockerZoneListFileDataSource();
        lockerZoneList = lockerZoneListDataSource.readData();
        requestListDataSource = new RequestListFileDataSource();
        requestList = requestListDataSource.readData();

        Staff staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());

        ArrayList<String> zoneList = staff.getZoneList();
        zoneListComboBox.getItems().addAll(zoneList);
        if(!staff.getCurrentZone().isEmpty()) {
            zoneListComboBox.setValue(staff.getCurrentZone());
            lockerZone = lockerZoneList.findZoneByName(staff.getCurrentZone());
            showGrid(lockerZone);
            showStats();
        } else {
            zoneListComboBox.setValue("");
        }
        zoneListComboBox.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> {
                    staff.setCurrentZone(newVal);
                    accountListDataSource.writeData(accountList);

                    lockerZone = lockerZoneList.findZoneByName(staff.getCurrentZone());
                    if(lockerZone != null){
                        showGrid(lockerZone);
                        showStats();
                    }
                });

        displayProfileImage();
        checkExpireRequest();

    }
    private void displayProfileImage() {
        profileCircle.setFill(new ImagePattern(loginSession.getCurrentAccount().getProfileImage()));
    }

    private void checkExpireRequest() {
        boolean isExpire = requestList.expireOverdueRequests(lockerZoneList);
        if(isExpire){
            requestListDataSource.writeData(requestList);
        }
    }

    private void loadPersonalSetting() {
        Setting setting = loginSession.getCurrentAccount().getSetting();

        if (setting != null) {
            rootPane.getStylesheets().removeIf(s -> s.contains("theme/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/theme/"+ setting.getTheme() +".css").toExternalForm());

            rootPane.getStylesheets().removeIf(s -> s.contains("fontSize/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontSize/"+ setting.getFontSize() +".css").toExternalForm());

            rootPane.getStylesheets().removeIf(s -> s.contains("fontFamily/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontFamily/" + setting.getFontFamily() +".css").toExternalForm());
        }

    }


    private void showStats(){
        lockerZone.updateCountLockerList();
        totalLabel.setText(String.valueOf(lockerZone.getTotalLocker()));
        availableLabel.setText(String.valueOf(lockerZone.getAvailableLocker()));
        unavailableLabel.setText(String.valueOf(lockerZone.getUnavailableLocker()));
        maintainLabel.setText(String.valueOf(lockerZone.getMaintainLocker()));
    }
    @FXML private void showGrid(LockerZone lockerZone){
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            ArrayList<Locker> lockerList = new ArrayList();
            lockerList.addAll(lockerZone.getLockerList());
            Collections.sort(lockerList);
            for (Locker locker : lockerList)
                FXComponent.addTo(vBox, "staff-locker-component", locker);
            lockerListScrollPane.setContent(vBox);
            lockerListScrollPane.setFitToWidth(true);
            lockerListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            lockerListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    @FXML protected void onLogoutButton() {
        try {
            loginSession.removeLoginSession();
            FXRouter.goTo("login");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onGoToManageKey() {
        try {
            FXRouter.goTo("main-staff-manage-key");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onGoToServiceLocker() {
        try {
            FXRouter.goTo("main-staff-service-locker");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onSettingButton() {
        try {
            FXRouter.goTo("settings", "main-staff-manage-locker");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onAddLockerButton() {
        try {
            FXRouter.goTo("staff-add-locker");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}