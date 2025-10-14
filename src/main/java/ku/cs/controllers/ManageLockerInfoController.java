package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import ku.cs.models.*;
import ku.cs.services.AccountListDataSource;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;

import java.io.IOException;

public class ManageLockerInfoController {
    @FXML private Label idLockerLabel;
    @FXML private Label userLabel;
    @FXML private Label startDateLabel;
    @FXML private Label endDateLabel;
    @FXML private Label typeLockerLabel;
    @FXML private Label typeKeyLabel;
    @FXML private Label passKeyLabel;
    @FXML private Label sizeLabel;
    @FXML private Label statusLockerLabel;
    @FXML private ImageView lockerImageView;
    @FXML private Button suspendButton;

    @FXML private StackPane rootPane;

    private Locker locker;
    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private Datasource<AccountList> accountDataSource;
    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;
    private Locker l;
    private AccountList accountList;
    private Staff staff;

    private LoginSession loginSession;

    @FXML
    public void initialize(){

        loginSession = LoginSession.getLoginSession();
        loadPersonalSetting();
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();
        accountDataSource = new AccountListDataSource("account-list.json");
        accountList = accountDataSource.readData();

        staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
        String zone = staff.getCurrentZone();
        lockerZone = lockerZoneList.findZoneByName(zone);


        Object data = FXRouter.getData();
        if(data instanceof Locker l){
            locker = l;
        }

        locker = findLocker(locker);

        showLocker();
        if(locker.getStatus() == 1){
            suspendButton.setDisable(true);
        }
        else if(locker.getStatus() == 0){
            resume();
            suspendButton.setDisable(false);
        }
        else if(locker.getStatus() == -1){
            suspend();
            suspendButton.setDisable(false);
        }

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

            rootPane.getStylesheets().removeIf(s -> s.contains("fontStyle/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontStyle/"+ setting.getFontStyle() +".css").toExternalForm());
        }

    }

    private void showLocker(){
        idLockerLabel.setText("Locker ID:   "+locker.getId());

        if(locker.getRequester().isEmpty()) userLabel.setText("-");
        else userLabel.setText(locker.getRequester());

        if(locker.getStartDate().isEmpty()) startDateLabel.setText("-");
        else startDateLabel.setText(locker.getStartDate());

        if(locker.getStartDate().isEmpty()) endDateLabel.setText("-");
        else endDateLabel.setText(locker.getEndDate());


        typeLockerLabel.setText(locker.getTypeLocker());
        if (locker instanceof ManualLocker manualLocker) typeKeyLabel.setText(manualLocker.getTypeKey());
        else typeKeyLabel.setText("Digital key");
        if (locker instanceof  ManualLocker manualLocker){
            if(locker.getPassKey().isEmpty()) passKeyLabel.setText("-");
            else passKeyLabel.setText(locker.getPassKey());
        }
        else passKeyLabel.setText(locker.getPassKey());
        sizeLabel.setText(String.valueOf(locker.getSize()));

        if(locker.getStatus() == 0) {
            statusLockerLabel.setStyle("-fx-text-fill: -fx-color-text-status0;");
            statusLockerLabel.setText("Available");
        }
        else if(locker.getStatus() == 1) {
            statusLockerLabel.setStyle("-fx-text-fill: -fx-color-text-status1;");
            statusLockerLabel.setText("In Use");
        }
        else if(locker.getStatus() == -1) {
            statusLockerLabel.setStyle("-fx-text-fill: -fx-color-text-status-1;");
            statusLockerLabel.setText("Maintenance");
        }

        if(locker.getItemsPicturePath().startsWith("/images/")){
            lockerImageView.setImage(new Image(getClass().getResource(locker.getItemsPicturePath()).toExternalForm()));
        }else{
            lockerImageView.setImage(new Image("file:"+locker.getItemsPicturePath(),true));
        }
    }
    private void suspend(){
        locker.setStatus(-1);
        suspendButton.setText("Resume");
        statusLockerLabel.setStyle("-fx-text-fill: -fx-color-text-status-1;");
        statusLockerLabel.setText("Maintenance");
    }
    private void resume(){
        locker.setStatus(0);
        suspendButton.setText("Suspend");
        statusLockerLabel.setStyle("-fx-text-fill: -fx-color-text-status0;");
        statusLockerLabel.setText("Available");
    }
    @FXML public void onBackButton(){
        try {
            FXRouter.goTo("main-staff-manage-locker");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }
    @FXML public void onSuspendButton(){
        if (locker.getStatus() == 0){
            suspend();
        }
        else if(locker.getStatus() == -1){
            resume();
        }
        lockerZone.updateCountLockerList();
        lockerZoneListDatasource.writeData(lockerZoneList);
    }
}
