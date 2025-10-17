package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class MainUserSelectZoneController {

    @FXML private Label usernameLabel;
    @FXML private Label filterLabel;

    @FXML private ScrollPane lockerListScrollPane;
    @FXML private Circle profileCircle;

    @FXML private ComboBox<String> selectZone;
    @FXML private ComboBox<String> lockerSizeCombo;
    @FXML private ComboBox<String> lockerTypeCombo;
    @FXML private ComboBox<String> keyTypeCombo;

    @FXML private HBox rootPane;

    private DataSource<RequestList> requestListDataSource;
    private DataSource<LockerZoneList> lockerZoneListDataSource;
    private LockerZoneList lockerZoneList;
    private RequestList requestList;
    private LoginSession loginSession;

    @FXML
    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        usernameLabel.setText(loginSession.getCurrentUsername());

        requestListDataSource = new RequestListFileDataSource();
        requestList = requestListDataSource.readData();
        checkExpireRequest();

        keyTypeCombo.setVisible(false);
        lockerSizeCombo.setVisible(false);
        lockerTypeCombo.setVisible(false);
        filterLabel.setVisible(false);
        loadPersonalSetting();
        displayProfileImage();
        setupLockerSizeCombo();
        setupLockerTypeCombo();
        setupKeyTypeCombo();
        lockerZoneListDataSource = new LockerZoneListFileDataSource();
        lockerZoneList = lockerZoneListDataSource.readData();
        for(LockerZone zone:lockerZoneList.getZoneList()){
            selectZone.getItems().add(zone.getZoneName());
        }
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

    private void setupKeyTypeCombo(){
        keyTypeCombo.getItems().addAll("ALL","Master Key","Cable Key");
        keyTypeCombo.setValue("ALL");
        keyTypeCombo.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    if(newVal==null){
                        return;
                    }
                    String selectedZone = selectZone.getValue();
                    if(selectedZone==null){return;}
                    LockerZone lockerZone = lockerZoneList.findZoneByName(selectedZone);
                    if(lockerZone==null){return;}

                    ArrayList<Locker> filtered = lockerZone.getLockerList();
                    if (!(newVal).equals("ALL")){
                        filtered = lockerZone.filterLockerKeyType(filtered, newVal);
                    }
                    String sizeSelected = lockerSizeCombo.getValue();
                    if(sizeSelected!=null && !sizeSelected.equals("ALL")){
                        int size = Integer.parseInt(sizeSelected);
                        filtered = lockerZone.filterLockerSize(filtered, size);
                    }

                    String typeLockerSelected = lockerTypeCombo.getValue();
                    if(typeLockerSelected!=null && !typeLockerSelected.equals("ALL")){
                        filtered = lockerZone.filterLockerType(filtered,typeLockerSelected);
                    }
                    showGrid(filtered, selectedZone);
                });
    }

    private void setupLockerTypeCombo(){
        lockerTypeCombo.getItems().addAll("ALL","Digital", "Manual");
        lockerTypeCombo.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    if(newVal==null){
                        return;
                    }

                    if(newVal.equals("Manual")){
                        keyTypeCombo.setVisible(true);
                    } else{
                        keyTypeCombo.setVisible(false);
                        keyTypeCombo.setValue("ALL");
                    }
                    String selectedZone = selectZone.getValue();
                    if(selectedZone==null){return;}
                    LockerZone lockerZone = lockerZoneList.findZoneByName(selectedZone);
                    if(lockerZone==null){return;}

                    ArrayList<Locker> filtered = lockerZone.getLockerList();

                    if (!(newVal).equals("ALL")){
                        filtered = lockerZone.filterLockerType(filtered, newVal);
                    }

                    String sizeSelected = lockerSizeCombo.getValue();
                    if(sizeSelected!=null && !sizeSelected.equals("ALL")){
                        int size = Integer.parseInt(sizeSelected);
                        filtered = lockerZone.filterLockerSize(filtered, size);
                    }

                    String typeKeySelected = keyTypeCombo.getValue();
                    if(typeKeySelected!=null && !typeKeySelected.equals("ALL")){
                        filtered = lockerZone.filterLockerKeyType(filtered,typeKeySelected);
                    }
                    showGrid(filtered, selectedZone);
                });
    }

    private void setupLockerSizeCombo() {
        lockerSizeCombo.getItems().addAll("ALL","1","2","3");
        lockerSizeCombo.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                   if(newVal==null){
                       return;
                   }

                   String selectedZone = selectZone.getValue();
                   if(selectedZone==null){return;}
                   LockerZone lockerZone = lockerZoneList.findZoneByName(selectedZone);
                   if(lockerZone==null){return;}

                   ArrayList<Locker> filtered = lockerZone.getLockerList();

                   if(!(newVal).equals("ALL")){
                       int size = Integer.parseInt(newVal);
                       filtered = lockerZone.filterLockerSize(filtered, size);
                   }
                   String typeLockerSelected = lockerTypeCombo.getValue();
                   if(typeLockerSelected!=null && !typeLockerSelected.equals("ALL")){
                       filtered = lockerZone.filterLockerType(filtered,typeLockerSelected);
                   }

                    String typeKeySelected = keyTypeCombo.getValue();
                    if(typeKeySelected!=null && !typeKeySelected.equals("ALL")){
                        filtered = lockerZone.filterLockerKeyType(filtered,typeKeySelected);
                    }

                   showGrid(filtered, selectedZone);
                });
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



    @FXML
    public void OnInfoRequestButton() {
        try {
            FXRouter.goTo("main-user-view-request");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }
    @FXML
    public  void onBackButton(){
        try{
            loginSession.removeLoginSession();
            FXRouter.goTo("login");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }


    @FXML
    public void OnSearchZone(){
        String selectedName = selectZone.getValue();
        if(selectedName==null){
            return;
        }
        LockerZone selectedZone = lockerZoneList.findZoneByName(selectedName);
        if(selectedZone!=null){
            lockerSizeCombo.setValue("ALL");
            lockerSizeCombo.setVisible(true);
            lockerTypeCombo.setValue("ALL");
            lockerTypeCombo.setVisible(true);
            keyTypeCombo.setValue("ALL");
            filterLabel.setVisible(true);
            ArrayList<Locker> lockers = selectedZone.getLockerList();
            showGrid(lockers, selectedZone.getZoneName());
        }
    }


    private void showGrid(ArrayList<Locker> lockers,String selectedZoneName){
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            vBox.setPadding(new Insets(10, 15, 10, 15));

            Collections.sort(lockers);
            for (Locker locker : lockers) {
                if(locker.getStatus()!=0)continue;
                if(locker.isInRequest())continue;
                HashMap<String,String> lockerDetails = new HashMap<>();
                lockerDetails.put("zone",selectedZoneName);
                lockerDetails.put("id", String.valueOf(locker.getId()));
                lockerDetails.put("typeLocker",locker.getTypeLocker());
                lockerDetails.put("sizeLocker", String.valueOf(locker.getSize()));
                if(locker instanceof ManualLocker ml) {
                    lockerDetails.put("typeKey", ml.getTypeKey());
                }
                FXComponent.addTo(vBox, "locker-component", lockerDetails);
            }
            lockerListScrollPane.setContent(vBox);
            lockerListScrollPane.setFitToWidth(true);
            lockerListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
            lockerListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        }

        catch(Exception e){
                    e.printStackTrace();
        }
    }


    @FXML
    public  void onLockerInfoButton(){
        try {
            FXRouter.goTo("main-user-info-locker");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onSetting() {
        try {
            FXRouter.goTo("settings", "main-user-zone");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
