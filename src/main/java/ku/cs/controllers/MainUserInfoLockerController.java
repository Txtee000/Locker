package ku.cs.controllers;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import ku.cs.models.*;
import ku.cs.services.Datasource;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class MainUserInfoLockerController {
    @FXML
    private ScrollPane LockerListScrollPane;
    @FXML
    private Label usernameLabel;
    private Datasource<LockerZoneList>  lockerZoneListDatasource;
    private LockerZoneList lockerZoneList;

    private LoginSession loginSession;

    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        usernameLabel.setText(loginSession.getCurrentUsername());
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();
        showGrid();
    }
    private void showGrid(){
        try{
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            for(LockerZone zone: lockerZoneList.getZoneList()){
              ArrayList<Locker> ownLocker = zone.getOwnLockerList(loginSession.getCurrentUsername());
              Collections.sort(ownLocker);
              for(Locker locker : ownLocker){
                  HashMap<String,String> lockerDetails = new HashMap<>();
                  lockerDetails.put("zone",zone.getZoneName());
                  lockerDetails.put("id",String.valueOf(locker.getId()));
                  lockerDetails.put("typeLocker",locker.getTypeLocker());
                  lockerDetails.put("sizeLocker",String.valueOf(locker.getSize()));
                  lockerDetails.put("itemsPicturePath",locker.getItemsPicturePath());
                  if(locker instanceof ManualLocker ml) {
                      lockerDetails.put("typeKey", ml.getTypeKey());
                  }
                  FXComponent.addTo(vBox,"user-own-locker-component",lockerDetails);
              }
            }
            LockerListScrollPane.setContent(vBox);
            LockerListScrollPane.setFitToWidth(true);
            LockerListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
            LockerListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    void OnInfoRequestButton() {
        try {
            FXRouter.goTo("main-user-view-request");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    void onBackButton() {
        try{
            loginSession.removeLoginSession();
            FXRouter.goTo("login");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    void onLockerInfoButton() {
        try {
            FXRouter.goTo("main-user-info-locker");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    void onServicePointButton() {
        try {
            FXRouter.goTo("main-user-zone");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onSetting() {
        try {
            FXRouter.goTo("settings", "main-user-zone");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
