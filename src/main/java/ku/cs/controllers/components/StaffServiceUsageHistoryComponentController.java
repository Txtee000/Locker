package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.*;
import ku.cs.services.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class StaffServiceUsageHistoryComponentController implements FXComponent.ComponentController {
    @FXML private Label nameUserLabel;
    @FXML private Label startDateLabel;
    @FXML private Label endDateLabel;
    @FXML private Label passKeyLabel;


    private DataSource<LockerZoneList> lockerZoneListDataSource;
    private DataSource<AccountList> accountListDataSource;
    private DataSource<RequestList> requestListDataSource;
    private RequestList requestList;
    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;
    private Staff staff;
    private AccountList accountList;
    private Request request;

    private LoginSession loginSession;

    @Override
    public void receiveData(Object data){
        loginSession = LoginSession.getLoginSession();
        lockerZoneListDataSource = new LockerZoneListFileDataSource();
        lockerZoneList = lockerZoneListDataSource.readData();
        accountListDataSource = new AccountListDataSource();
        accountList = accountListDataSource.readData();
        requestListDataSource = new RequestListFileDataSource();
        requestList = requestListDataSource.readData();

        staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
        String zone = staff.getCurrentZone();
        lockerZone = lockerZoneList.findZoneByName(zone);

        if(data instanceof Request r){
            request = r;
        }
        showLocker();
    }

    private void showLocker(){
        nameUserLabel.setText(request.getRequester());
        if(!request.getStartDate().isEmpty()) startDateLabel.setText(formatDate(request.getStartDate()));
        else startDateLabel.setText("-");
        if(!request.getEndDate().isEmpty()) endDateLabel.setText(formatDate(request.getEndDate()));
        else endDateLabel.setText("-");
        passKeyLabel.setText(request.getPassUsed());
    }

    private String formatDate(String dateString) {
        if (dateString == null || dateString.isEmpty()) return "-";

        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy\n    HH:mm");

        LocalDateTime dateTime = LocalDateTime.parse(dateString, inputFormatter);
        return dateTime.format(outputFormatter);
    }
}
