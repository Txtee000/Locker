package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import ku.cs.models.Authentication;
import ku.cs.models.Locker;
import ku.cs.models.LockerZone;
import ku.cs.models.LockerZoneList;
import ku.cs.services.Datasource;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;

import java.io.IOException;
import java.util.ArrayList;

public class MainUserSelectZoneController {
    @FXML private Label usernameLabel;
    @FXML private ScrollPane lockerListScollPane;
    @FXML private ComboBox<String> selectZone;

    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private LockerZoneList lockerZoneList;

    @FXML
    public void initialize() {
        usernameLabel.setText(Authentication.currentUsername);
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();

        for(LockerZone zone:lockerZoneList.getZoneList()){
            selectZone.getItems().add(zone.getZoneName());
        }
    }
    @FXML
    protected  void onBackButton(){
        try{
            FXRouter.goTo("login");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }
    @FXML
    protected void OnSearchZone(){
        String selectedName = selectZone.getValue();
        if(selectedName==null){
            return;
        }
        LockerZone selectedZone = lockerZoneList.findZoneByName(selectedName);
        if(selectedZone!=null){
            showGrid(selectedZone);
        }
    }
    private void showGrid(LockerZone selectedZone){
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            for (Locker locker : selectedZone.getLockerList()) {
                FXComponent.addTo(vBox, "locker-component", locker);
            }
            lockerListScollPane.setContent(vBox);
            lockerListScollPane.setFitToWidth(true);
            lockerListScollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            lockerListScollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        }

        catch(Exception e){
                    e.printStackTrace();
        }


    }


    @FXML
    protected  void onLockerRequest(){
        try {
            FXRouter.goTo("user-request-locker");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected  void onLockerInfoButton(){
        try {
            FXRouter.goTo("main-user-info-locker");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onSettingButton() {
        try {
            FXRouter.goTo("settings", "main-user-zone");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
