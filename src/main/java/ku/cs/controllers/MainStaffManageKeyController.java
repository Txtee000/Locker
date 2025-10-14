package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.AccountList;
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
    @FXML private ComboBox<String> zoneListComboBox;
    @FXML private ScrollPane keyListScrollPane;
    @FXML private Label totalLabel;
    @FXML private Circle profileCircle;
    @FXML private HBox rootPane;

    private Datasource<AccountList>  accountDataSource;
    private AccountList accountList;
    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;

    private LoginSession loginSession;

    @FXML
    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        loadPersonalSetting();

        usernameLabel.setText(loginSession.getCurrentUsername());
        accountDataSource = new AccountListDataSource("account-list.json");
        accountList = accountDataSource.readData();
        Staff staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();

        ArrayList<String> zoneList = staff.getZoneList();
        zoneListComboBox.getItems().addAll(zoneList);
        if(!staff.getCurrentZone().isEmpty()) {
            zoneListComboBox.setValue(staff.getCurrentZone());
            lockerZone = lockerZoneList.findZoneByName(staff.getCurrentZone());
            showGrid(lockerZone);
            totalLabel.setText(String.valueOf(lockerZone.getKeyList().size()));
        } else {
            zoneListComboBox.setValue(null);
        }

        displayProfileImage();
        zoneListComboBox.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> {
                    staff.setCurrentZone(newVal);
                    accountDataSource.writeData(accountList);

                    lockerZone = lockerZoneList.findZoneByName(staff.getCurrentZone());
                    if(lockerZone != null){
                        showGrid(lockerZone);
                        totalLabel.setText(String.valueOf(lockerZone.getKeyList().size()));
                    }
        });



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

            rootPane.getStylesheets().removeIf(s -> s.contains("fontStyle/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontStyle/"+ setting.getFontStyle() +".css").toExternalForm());
        }

    }


    @FXML private void showGrid(LockerZone lockerZone){
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            ArrayList<Key> keyList = new ArrayList();
            keyList.addAll(lockerZone.getKeyList());
            Collections.sort(keyList);
            for (Key key : keyList) {
                FXComponent.addTo(vBox, "staff-key-component", key);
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
            loginSession.removeLoginSession();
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
