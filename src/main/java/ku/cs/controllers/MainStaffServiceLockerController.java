package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.util.ArrayList;
import java.util.Collections;

public class MainStaffServiceLockerController   {
    @FXML private Label usernameLabel;
    @FXML private ComboBox<String> zoneListComboBox;
    @FXML private ScrollPane lockerListScrollPane;
    @FXML private StackPane changePassKeyContent;
    @FXML private Label lockerLabel;
    @FXML private TextField newPassKeyTextField;
    @FXML private Label errorLabel;
    @FXML private Circle profileCircle;

    @FXML private StackPane rootPane;


    private DataSource<AccountList> accountListDataSource;
    private DataSource<LockerZoneList> lockerZoneListDataSource;
    private AccountList accountList;
    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;
    private Locker locker;

    private LoginSession loginSession;

    @FXML
    public void initialize() {
        loginSession = LoginSession.getLoginSession();

        changePassKeyContent.setVisible(false);
        loadPersonalSetting();
        usernameLabel.setText(loginSession.getCurrentUsername());

        accountListDataSource = new AccountListDataSource();
        accountList = accountListDataSource.readData();
        lockerZoneListDataSource = new LockerZoneListFileDataSource();
        lockerZoneList = lockerZoneListDataSource.readData();

        Staff staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());

        ArrayList<String> zoneList = staff.getZoneList();
        zoneListComboBox.getItems().addAll(zoneList);
        if(!staff.getCurrentZone().isEmpty()) {
            zoneListComboBox.setValue(staff.getCurrentZone());
            lockerZone = lockerZoneList.findZoneByName(staff.getCurrentZone());
            showGrid(lockerZone);
        } else {
            zoneListComboBox.setValue(null);
        }

        zoneListComboBox.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> {
                    staff.setCurrentZone(newVal);
                    accountListDataSource.writeData(accountList);

                    lockerZone = lockerZoneList.findZoneByName(staff.getCurrentZone());
                    if(lockerZone != null){
                        showGrid(lockerZone);
                    }
                });
        displayProfileImage();
        Object data = FXRouter.getData();
        if(data instanceof Locker l ){
            Locker locker_tmp = l;
            locker = findLocker(locker_tmp);
            changePassKeyContent.setVisible(true);
            lockerLabel.setText("Locker " +locker.getId());
            errorLabel.setText("");
            try{
                FXRouter.goTo("main-staff-service-locker",null);
            }catch (Exception e){
                throw new RuntimeException(e);
            }
        }

    }
    private void displayProfileImage() {
        profileCircle.setFill(new ImagePattern(loginSession.getCurrentAccount().getProfileImage()));
    }
    private Locker findLocker(Locker locker_tmp){
        for (Locker l : lockerZone.getLockerList()) {
            if (l.getId() == locker_tmp.getId()) return l;
        }
        return null;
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

    @FXML private void showGrid(LockerZone lockerZone){
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            ArrayList<Locker> lockerList = new ArrayList();
            lockerList.addAll(lockerZone.getLockerList());
            Collections.sort(lockerList);
            for (Locker locker : lockerList) {
                if(locker.getStatus() == 1){
                    FXComponent.addTo(vBox, "staff-service-locker-component", locker);
                }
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

    @FXML protected void onConfirmChangePassKeyButton(){

        String newPassKey = newPassKeyTextField.getText();
        if(newPassKey.isEmpty()){
            errorLabel.setText("Enter New Password");
        }
        else if(newPassKey.equals(locker.getPassKey())){
            errorLabel.setText("Password cannot be the same as old one.");
        }
        else{
            locker.setPassKey(newPassKey);
            lockerZoneListDataSource.writeData(lockerZoneList);
            changePassKeyContent.setVisible(false);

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
    @FXML protected void onHistoryLockerButton(){
        try{
            FXRouter.goTo("main-staff-service-locker-history");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onSettingButton(){
        try{
            FXRouter.goTo("settings", "main-staff-service-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onRequestButton(){
        try{
            FXRouter.goTo("main-staff-service-locker-request");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
