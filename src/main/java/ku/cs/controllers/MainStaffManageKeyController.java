package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import ku.cs.models.AccountList;
import ku.cs.models.Authentication;
import ku.cs.models.LockerZoneList;
import ku.cs.models.Staff;
import ku.cs.services.AccountListDataSource;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import ku.cs.models.*;
import ku.cs.services.*;

import java.util.ArrayList;
import java.util.Collections;

public class MainStaffManageKeyController {
    @FXML private Label usernameLabel;
    @FXML private ChoiceBox<String> zoneListChoiceBox;
    @FXML private ScrollPane keyListScrollPane;

    private Datasource<AccountList>  accountDataSource;
    private AccountList accountList;
    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;
    @FXML
    public void initialize() {

        usernameLabel.setText(Authentication.currentUsername);
        accountDataSource = new AccountListDataSource("account-list.json");
        accountList = accountDataSource.readData();
        Staff staff = (Staff) accountList.findAccountByUsername(Authentication.currentUsername);
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();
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

        zoneListChoiceBox.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldValue, newValue) -> {
                    staff.setCurrentZone(newValue);
                    accountDataSource.writeData(accountList);
                    staffListDatasource.writeData(staffList);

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
            ArrayList<Key> keyList = new ArrayList();
            keyList.addAll(lockerZone.getKeyList());
            Collections.sort(keyList);
            for (Key key : keyList) {
                FXComponent.addTo(vBox, "keyStaff-component", key);
            }

            keyListScrollPane.setContent(vBox);
            keyListScrollPane.setFitToWidth(true);
            keyListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            keyListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        }
        catch(Exception e){
            e.printStackTrace();
        }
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
