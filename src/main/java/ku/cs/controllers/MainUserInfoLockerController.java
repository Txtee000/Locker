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
import ku.cs.services.DataSource;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDataSource;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class MainUserInfoLockerController {
    @FXML private ScrollPane lockerListScrollPane;
    @FXML private Label usernameLabel;
    @FXML private ComboBox<String> zoneCombo;
    private DataSource<LockerZoneList> lockerZoneListDataSource;
    private LockerZoneList lockerZoneList;
    @FXML private Circle profileCircle;
    private LoginSession loginSession;

    @FXML HBox rootPane;

    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        usernameLabel.setText(loginSession.getCurrentUsername());
        displayProfileImage();
        loadPersonalSetting();
        lockerZoneListDataSource = new LockerZoneListFileDataSource();
        lockerZoneList = lockerZoneListDataSource.readData();
        setupZoneCombo();
        showGrid("ALL");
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

            rootPane.getStylesheets().removeIf(s -> s.contains("fontFamily/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontFamily/" + setting.getFontFamily() +".css").toExternalForm());
        }

    }

    private void setupZoneCombo(){
        zoneCombo.getItems().addAll("ALL");
       for(LockerZone zone:lockerZoneList.getZoneList()){
           zoneCombo.getItems().add(zone.getZoneName());
       }
       zoneCombo.setValue("ALL");
       zoneCombo.getSelectionModel().selectedItemProperty().addListener(
               (obs, oldVal, newVal) -> {
                   if(newVal==null){
                       return;
                   }
                   showGrid(newVal);
               });
    }

    private void addZoneLockersToVBox(VBox vBox,LockerZone zone){
        ArrayList<Locker> ownLocker = zone.getOwnLockerList(loginSession.getCurrentUsername());
        Collections.sort(ownLocker);
        for (Locker locker : ownLocker) {
            if (approveShowLocker(locker)) {
                HashMap<String, String> lockerDetails = new HashMap<>();
                lockerDetails.put("zone", zone.getZoneName());
                lockerDetails.put("id", String.valueOf(locker.getId()));
                lockerDetails.put("typeLocker", locker.getTypeLocker());
                lockerDetails.put("sizeLocker", String.valueOf(locker.getSize()));
                lockerDetails.put("itemsPicturePath", locker.getItemsPicturePath());
                lockerDetails.put("passKey",locker.getPassKey());
                if (locker instanceof ManualLocker ml) {
                    lockerDetails.put("typeKey", ml.getTypeKey());
                }
                try {
                    FXComponent.addTo(vBox, "user-own-locker-component", lockerDetails);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    private void showGrid(String selectedZone){
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            vBox.setPadding(new Insets(10, 15, 10, 15));
            if (selectedZone.equals("ALL")) {
                for (LockerZone zone : lockerZoneList.getZoneList()) {
                    addZoneLockersToVBox(vBox, zone);
                }
            }else{
                LockerZone zone = lockerZoneList.findZoneByName(selectedZone);
                if (zone != null) {
                    addZoneLockersToVBox(vBox,zone);
                }
            }
            lockerListScrollPane.setContent(vBox);
            lockerListScrollPane.setFitToWidth(true);
            lockerListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
            lockerListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private boolean approveShowLocker(Locker locker){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String s = locker.getStartDate();
        String e = locker.getEndDate();
        if(s==null || e==null || s.isEmpty() || e.isEmpty()){return false;}
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime start = LocalDateTime.parse(s,formatter);
        LocalDateTime end = LocalDateTime.parse(e,formatter);
        if(now.isBefore(start) ||  now.isAfter(end)){
            return false;
        }
        return true;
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
    public void onBackButton() {
        try{
            loginSession.removeLoginSession();
            FXRouter.goTo("login");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onServicePointButton() {
        try {
            FXRouter.goTo("main-user-zone");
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
