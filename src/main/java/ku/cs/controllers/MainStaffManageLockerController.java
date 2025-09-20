package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import ku.cs.models.*;
import ku.cs.services.*;

import java.util.ArrayList;
import java.util.Collections;

public class MainStaffManageLockerController {
    @FXML private Label usernameLabel;
    @FXML private ChoiceBox<String> zoneListChoiceBox;
    @FXML private ScrollPane lockerListScrollPane;

    private Datasource<StaffList> datasourceStaff;
    private Datasource<LockerZoneList> datasourceLockerZoneList;
    private StaffList staffList;
    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;

    @FXML
    public void initialize() {


        usernameLabel.setText(Authentication.currentUsername);
        datasourceStaff = new StaffListFileDatasource("staff-list.json");
        staffList = datasourceStaff.readData();
        datasourceLockerZoneList = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = datasourceLockerZoneList.readData();

        Staff staff = staffList.findStaffListByUsername(Authentication.currentUsername);

        ArrayList<String> zoneList = staff.getZoneList();
        zoneListChoiceBox.getItems().addAll(zoneList);
        if(staff.getCurrentZone() != null) {
            zoneListChoiceBox.setValue(staff.getCurrentZone());
            lockerZone = lockerZoneList.findZoneByName(staff.getCurrentZone());
            showGrid(lockerZone);
        }
        else{
            zoneListChoiceBox.setValue(null);
        }

        // ดัก event เวลาเลือกค่า
        zoneListChoiceBox.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> {
                    staff.setCurrentZone(newVal);
                    datasourceStaff.writeData(staffList);

                    lockerZone = lockerZoneList.findZoneByName(staff.getCurrentZone());
                    if(lockerZone != null){
                        showGrid(lockerZone);
                    }
                });
    }

    @FXML private void showGrid(LockerZone lockerZone){
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            ArrayList<Locker> lockerList = new ArrayList();
            lockerList.addAll(lockerZone.getLockerList());
            lockerList.addAll(lockerZone.getManualLockerList());
            Collections.sort(lockerList);
            for (Locker locker : lockerList) {
                FXComponent.addTo(vBox, "lockerStaff-component", locker);
            }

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

    @FXML protected void addZone(){ // must remove on final version
        try {
            FXRouter.goTo("debug-add-zone");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}