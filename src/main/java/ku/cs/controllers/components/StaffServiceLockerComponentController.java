package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import ku.cs.models.*;
import ku.cs.services.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class StaffServiceLockerComponentController implements FXComponent.ComponentController {
    @FXML private Label idLabel;
    @FXML private Label nameUserLabel;
    @FXML private Label startDateLabel;
    @FXML private Label endDateLabel;
    @FXML private Label durationStatusLabel;
    @FXML private Button disableButton;

    private Locker locker;
    private DataSource<LockerZoneList> lockerZoneListDataSource;
    private DataSource<AccountList> accountListDataSource;
    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;
    private Staff staff;
    private AccountList accountList;
    private Key key;

    private LoginSession loginSession;

    @Override
    public void receiveData(Object data){
        loginSession = LoginSession.getLoginSession();
        if(data instanceof Locker l){
            locker = l;
        }

        clearLocker();
        showLocker();

        lockerZoneListDataSource = new LockerZoneListFileDataSource();
        lockerZoneList = lockerZoneListDataSource.readData();
        accountListDataSource = new AccountListDataSource();
        accountList = accountListDataSource.readData();

        staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
        String zone = staff.getCurrentZone();
        lockerZone = lockerZoneList.findZoneByName(zone);

        locker = findLocker(locker);

    }

    private Locker findLocker(Locker locker_tmp){
        for (Locker l : lockerZone.getLockerList()) {
            if (l.getId() == locker_tmp.getId()) return l;
        }
        return null;
    }

    private void clearLocker(){
        idLabel.setText("");
        nameUserLabel.setText("");
        startDateLabel.setText("");
        endDateLabel.setText("");
        durationStatusLabel.setText("");
    }

    private void showLocker(){
        if(locker != null){
            idLabel.setText(String.valueOf(locker.getId()));
            if(!locker.getRequester().isEmpty()) nameUserLabel.setText(String.valueOf(locker.getRequester()));
            else nameUserLabel.setText("-");

            if(!locker.getStartDate().isEmpty()) startDateLabel.setText(formatDate(locker.getStartDate()));
            else startDateLabel.setText("-");
            if(!locker.getEndDate().isEmpty()) endDateLabel.setText(formatDate(locker.getEndDate()));
            else endDateLabel.setText("-");

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime now = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
            LocalDateTime end = LocalDateTime.parse(locker.getEndDate(), formatter);

            if(end.isAfter(now) || end.isEqual(now)) {
                durationStatusLabel.setStyle("-fx-text-fill: -fx-color-text-status0;");
                disableButton.disableProperty().set(true);
                durationStatusLabel.setText("In time");
            }
            else {
                durationStatusLabel.setStyle("-fx-text-fill: -fx-color-text-status1;");
                disableButton.disableProperty().set(false);
                durationStatusLabel.setText("Expired");
            }
        }
    }
    private String formatDate(String dateString) {
        if (dateString == null || dateString.isEmpty()) return "-";

        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy\n    HH:mm");

        LocalDateTime dateTime = LocalDateTime.parse(dateString, inputFormatter);
        return dateTime.format(outputFormatter);
    }
    @FXML
    public void onDisableButton(){
        ArrayList<Key> keyList = lockerZone.getKeyList();
        for (Key k : keyList) {
            if (k.getLockerId() == locker.getId()){
                key = k;
            }
        }
            locker.setRequester("");
            locker.setStartDate("");
            locker.setEndDate("");
            locker.setStatus(0);

            locker.clearLocker();
            lockerZone.updateCountLockerList();


        if(locker instanceof ManualLocker ml){

            locker.setPassKey("");
            key.setLockerId(0);
            key.setAvailable(true);
            try{
                lockerZoneListDataSource.writeData(lockerZoneList);
                FXRouter.goTo("main-staff-service-locker");
            }catch (Exception e){
                throw new RuntimeException(e);
            }
        }
        else if(locker instanceof Locker l){
            try{
                lockerZoneListDataSource.writeData(lockerZoneList);
                FXRouter.goTo("main-staff-service-locker", locker);
            }catch (Exception e){
                throw new RuntimeException(e);
            }

        }


    }
}
