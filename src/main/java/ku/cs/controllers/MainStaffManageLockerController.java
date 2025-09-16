package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import ku.cs.models.Authentication;
import ku.cs.models.Staff;
import ku.cs.models.StaffList;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.StaffListFileDatasource;

import java.util.ArrayList;

public class MainStaffManageLockerController {
    @FXML private Label usernameLabel;
    @FXML private ChoiceBox<String> zoneListChoiceBox;
    private Datasource<StaffList> datasourceStaff;
    private StaffList staffList;

    @FXML
    public void initialize() {


        usernameLabel.setText(Authentication.currentUsername);
        datasourceStaff = new StaffListFileDatasource("staff-list.json");
        staffList = datasourceStaff.readData();
        Staff staff = staffList.findStaffListByUsername(Authentication.currentUsername);

        ArrayList<String> zoneList = staff.getZoneList();

        zoneListChoiceBox.getItems().addAll(zoneList);
        if (!zoneList.isEmpty()) {
            zoneListChoiceBox.setValue(zoneList.get(0));
        } else {
            zoneListChoiceBox.setValue(null); // หรือข้อความ placeholder
        }



        // ดัก event เวลาเลือกค่า
        zoneListChoiceBox.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> {
                    staff.setCurrentZone(newVal);
                    datasourceStaff.writeData(staffList);
                });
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