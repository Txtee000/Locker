package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import ku.cs.controllers.MainStaffServiceLockerRequestController;
import ku.cs.models.*;
import ku.cs.services.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class StaffServiceRequesterComponentController implements FXComponent.ComponentController {
    @FXML private Label idLabel;
    @FXML private Label nameUserLabel;
    @FXML private Label startDateLabel;
    @FXML private Label endDateLabel;
    @FXML private Label lockerSizeLabel;
    @FXML private HBox requesterBox;


    private Locker locker;
    private ManualLocker manualLocker;
    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private Datasource<AccountList> accountDataSource;
    private Datasource<RequestList> requestListDatasource;
    private LockerZoneList lockerZoneList;
    private RequestList requestList;
    private LockerZone lockerZone;
    private Request request;
    private Staff staff;
    private AccountList accountList;

    private LoginSession loginSession;

    private MainStaffServiceLockerRequestController mainController;


    @Override
    public void receiveData(Object data) {
        loginSession = LoginSession.getLoginSession();

        if (data instanceof Object[] arr) {
            mainController = (MainStaffServiceLockerRequestController) arr[0];
            request = (Request) arr[1];
        }

        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();
        accountDataSource = new AccountListDataSource("account-list.json");
        accountList = accountDataSource.readData();
        requestListDatasource = new RequestListFileDatasource("request-list.json");
        requestList = requestListDatasource.readData();

        staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
        String zone = staff.getCurrentZone();
        lockerZone = lockerZoneList.findZoneByName(zone);

        request = findRequest(request);
        locker = findLocker(request);

        showLocker();
    }

    private Request findRequest(Request request_tmp){
        for (Request r : requestList.getRequestList()) {
            if (r.getLockerRequestId() == request_tmp.getLockerRequestId()) return r;
        }
        return null;
    }
    private Locker findLocker(Request request_tmp){
        for (Locker l : lockerZone.getLockerList()) {
            if (l.getId() == request_tmp.getLockerRequestId()) return l;
        }
        return null;
    }

    private void showLocker(){
        if(request != null){
            idLabel.setText(String.valueOf(request.getLockerRequestId()));
            if(!request.getRequester().isEmpty()) nameUserLabel.setText(String.valueOf(request.getRequester()));
            else nameUserLabel.setText("-");

            if(!request.getStartDate().isEmpty()) startDateLabel.setText(formatDate(request.getStartDate()));
            else startDateLabel.setText("-");
            if(!request.getEndDate().isEmpty()) endDateLabel.setText(formatDate(request.getEndDate()));
            else endDateLabel.setText("-");

            lockerSizeLabel.setText(String.valueOf(locker.getSize()));


        }
    }
    private String formatDate(String dateString) {
        if (dateString == null || dateString.isEmpty()) return "-";

        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy\n\tHH:mm");

        LocalDateTime dateTime = LocalDateTime.parse(dateString, inputFormatter);
        return dateTime.format(outputFormatter);
    }

    @FXML
    public void onSelectRequest(MouseEvent event){
        if (mainController != null) {
            mainController.highlightSelectedRequester(this);
            mainController.loadKeyForSelectedRequest(request);
        }
        requesterBox.setStyle(
                "-fx-background-color: linear-gradient(to right, rgb(74,63,194), rgb(142,134,240));" +
                        "-fx-background-radius: 20;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 12, 0.15, 0, 2);"+
                        "-fx-background-insets: 0;" );
        lockerSizeLabel.setStyle("-fx-text-fill: white;");
        idLabel.setStyle("-fx-text-fill: white;");
        nameUserLabel.setStyle("-fx-text-fill: white;");
        endDateLabel.setStyle("-fx-text-fill: white;");
        startDateLabel.setStyle("-fx-text-fill: white;");

    }
    public void resetColor() {
        requesterBox.setStyle(
                "-fx-background-radius: 20;" +
                        "-fx-background-insets: 0;" +
                        "-fx-background-color: white;"
        );
        lockerSizeLabel.setStyle("-fx-text-fill: black;");
        idLabel.setStyle("-fx-text-fill: black;");
        endDateLabel.setStyle("-fx-text-fill: black;");
        startDateLabel.setStyle("-fx-text-fill: black;");
        nameUserLabel.setStyle("-fx-text-fill: black;");
    }


}
