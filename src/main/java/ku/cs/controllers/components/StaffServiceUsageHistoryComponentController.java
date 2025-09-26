package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import ku.cs.controllers.MainStaffServiceLockerHistoryController;
import ku.cs.controllers.MainStaffServiceLockerRequestController;
import ku.cs.models.*;
import ku.cs.services.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class StaffServiceUsageHistoryComponentController implements FXComponent.ComponentController {
    @FXML private Label nameUserLabel;
    @FXML private Label startDateLabel;
    @FXML private Label endDateLabel;
    @FXML private Label passKeyLabel;


    private Locker locker;
    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private Datasource<AccountList> accountDataSource;
    private Datasource<RequestList> requestListDatasource;
    private RequestList requestList;
    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;
    private Staff staff;
    private AccountList accountList;
    private Request request;

    private static StaffServiceLockerHistoryComponentController selectedController;
    private LoginSession loginSession;

    @Override
    public void receiveData(Object data){
        loginSession = LoginSession.getLoginSession();
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();
        accountDataSource = new AccountListDataSource("account-list.json");
        accountList = accountDataSource.readData();
        requestListDatasource = new RequestListFileDatasource("request-list.json");
        requestList = requestListDatasource.readData();

        staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
        String zone = staff.getCurrentZone();
        lockerZone = lockerZoneList.findZoneByName(zone);

        if(data instanceof Request r){
            request = r;
            request = requestList.findRequest(r.getLockerRequestId());
        }

        clearLocker();
        showLocker();
    }


    private void clearLocker(){
        nameUserLabel.setText("");
        startDateLabel.setText("");
        endDateLabel.setText("");
        passKeyLabel.setText("");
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
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy\n\tHH:mm");

        LocalDateTime dateTime = LocalDateTime.parse(dateString, inputFormatter);
        return dateTime.format(outputFormatter);
    }
}
