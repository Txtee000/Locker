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

public class MainStaffManageKeyController {
    @FXML private Label usernameLabel;
    @FXML private ChoiceBox<String> zoneListChoiceBox;

    private Datasource<StaffList> staffListDatasource;
    private StaffList staffList;
    @FXML
    public void initialize() {

        usernameLabel.setText(Authentication.currentUsername);
        staffListDatasource = new StaffListFileDatasource("staff-list.json");
        staffList = staffListDatasource.readData();
        Staff staff = staffList.findStaffListByUsername(Authentication.currentUsername);

        ArrayList<String> zoneList = staff.getZoneList();
        zoneListChoiceBox.getItems().addAll(zoneList);
        if(staff.getCurrentZone() != null) {
            zoneListChoiceBox.setValue(staff.getCurrentZone());
        }
        else{
            zoneListChoiceBox.setValue(null);
        }

        zoneListChoiceBox.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldValue, newValue) -> {
                    staff.setCurrentZone(newValue);
                    staffListDatasource.writeData(staffList);
                });
    }

    @FXML protected void onLogoutButton(){
        try{
            FXRouter.goTo("login");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onGoToManageKey(){
        try{
            FXRouter.goTo("main-staff-manage-key");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onGoToManageLocker(){
        try{
            FXRouter.goTo("main-staff-manage-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onGoToServiceLocker(){
        try{
            FXRouter.goTo("main-staff-service-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onSettingButton(){
        try{
            FXRouter.goTo("settings", "main-staff-manage-key");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onAddKeyButton(){
        try{
            FXRouter.goTo("staff-add-key");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
