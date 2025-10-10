package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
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
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;

public class MainUserSelectZoneController {
    @FXML private Label usernameLabel;
    @FXML private ScrollPane lockerListScrollPane;
    @FXML private Circle profileCircle;
    @FXML private ComboBox<String> selectZone;

    @FXML private HBox rootPane;

    private HashMap<String,String> SelectedLocker = new HashMap<>();
    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private LockerZoneList lockerZoneList;
    private ArrayList<Locker> lockerList;

    private LoginSession loginSession;

    @FXML
    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        usernameLabel.setText(loginSession.getCurrentUsername());
        loadPersonalSetting();
        displayProfileImage();
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();
        for(LockerZone zone:lockerZoneList.getZoneList()){
            selectZone.getItems().add(zone.getZoneName());
        }
    }
    private void displayProfileImage() {
        profileCircle.setFill(new ImagePattern(loginSession.getCurrentAccount().getProfileImage()));
    }

    private void loadPersonalSetting() {
        Setting setting = loginSession.getCurrentAccount().getSetting();

        rootPane.getStylesheets().removeIf(s -> s.contains("theme/"));
        rootPane.getStylesheets().add(getClass().getResource("/css/theme/"+ setting.getTheme() +".css").toExternalForm());

        rootPane.getStylesheets().removeIf(s -> s.contains("fontSize/"));
        rootPane.getStylesheets().add(getClass().getResource("/css/fontSize/"+ setting.getFontSize() +".css").toExternalForm());

        rootPane.getStylesheets().removeIf(s -> s.contains("fontStyle/"));
        rootPane.getStylesheets().add(getClass().getResource("/css/fontStyle/"+ setting.getFontStyle() +".css").toExternalForm());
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
    protected  void onBackButton(){
        try{
            loginSession.removeLoginSession();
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
            vBox.setPadding(new Insets(10, 15, 10, 15));
            lockerList = new ArrayList<>();
            lockerList.addAll(selectedZone.getLockerList());
            Collections.sort(lockerList);
            for (Locker locker : lockerList) {
                if(locker.getStatus()!=0)continue;
                if(locker.isInRequest())continue;
                HashMap<String,String> lockerDetails = new HashMap<>();
                lockerDetails.put("zone",selectedZone.getZoneName());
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
    protected  void onLockerInfoButton(){
        try {
            FXRouter.goTo("main-user-info-locker");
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
