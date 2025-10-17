package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import ku.cs.controllers.components.StaffServiceRequestKeyComponentController;
import ku.cs.controllers.components.StaffServiceRequesterComponentController;
import ku.cs.models.*;
import ku.cs.services.*;

import java.util.ArrayList;

public class MainStaffServiceLockerRequestController {


    @FXML private ScrollPane requestListScrollPane;
    @FXML private ScrollPane keyListScrollPane;
    @FXML private Label errorLabel;
    @FXML private VBox rootPane;


    private DataSource<AccountList> accountListDataSource;
    private DataSource<LockerZoneList> lockerZoneListDataSource;
    private DataSource<RequestList> requestListDataSource;
    private AccountList accountList;
    private RequestList requestList;
    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;
    private Locker locker;
    private Request request;
    private Key key;

    private LoginSession loginSession;
    private SelectedRequest selectedRequest;
    private StaffServiceRequesterComponentController lastSelectedRequester;
    private StaffServiceRequestKeyComponentController lastSelectedKey;



    @FXML public void initialize(){

        loginSession = LoginSession.getLoginSession();
        loadPersonalSetting();
        selectedRequest = SelectedRequest.getSelectRequest();

        accountListDataSource = new AccountListDataSource();
        accountList = accountListDataSource.readData();
        lockerZoneListDataSource = new LockerZoneListFileDataSource();
        lockerZoneList = lockerZoneListDataSource.readData();
        requestListDataSource = new RequestListFileDataSource();
        requestList = requestListDataSource.readData();

        Staff staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
        String zone = staff.getCurrentZone();
        lockerZone = lockerZoneList.findZoneByName(zone);

        errorLabel.setText("");
        showGridRequest(requestList);

    }
    public void loadKeyForSelectedRequest(Request request){
        selectedRequest.setRequest(request);
        selectedRequest.setKey(null);
        showGridKey(selectedRequest.getRequest());
    }
    public void highlightSelectedRequester(StaffServiceRequesterComponentController newSelected) {
        if (lastSelectedRequester != null && lastSelectedRequester != newSelected) {
            lastSelectedRequester.resetColor();
        }

        lastSelectedRequester = newSelected;
    }
    public void highlightSelectedKey(StaffServiceRequestKeyComponentController newSelected) {
        if (lastSelectedKey != null && lastSelectedKey != newSelected) {
            lastSelectedKey.resetColor();
        }

        lastSelectedKey = newSelected;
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

    @FXML private void showGridRequest(RequestList requestList){
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            ArrayList<Request> requests = new ArrayList();
            requests.addAll(requestList.getRequestList());
            for (Request request : requests) {
                if(request.getStatus() == 0 && !request.isExpired() &&request.getLockerRequestZone().equals(lockerZone.getZoneName())){
                    FXComponent.addTo(vBox, "staff-service-requester-component", new Object[]{this, request});
                }
                else if(request.getStatus() == 0 && request.isExpired() && request.getLockerRequestZone().equals(lockerZone.getZoneName())){
                    lockerZone.findLockerById(request.getLockerRequestId()).setInRequest(false);
                    lockerZoneListDataSource.writeData(lockerZoneList);
                }

            }

            requestListScrollPane.setContent(vBox);
            requestListScrollPane.setFitToWidth(true);
            requestListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            requestListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    @FXML private void showGridKey(Request request) {
        try {
            Locker lockerSelect = lockerZone.findLockerById(request.getLockerRequestId());
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            ArrayList<Key> keyList = lockerZone.getKeyList();

            if (lockerSelect instanceof ManualLocker ml) {
                for (Key key : keyList) {
                    if (key.getTYPEKEY().equals(ml.getTypeKey()) && key.isAvailable()) {
                        FXComponent.addTo(vBox, "staff-service-request-key-component",
                                new Object[]{ this, key });
                    }
                }
            } else if (lockerSelect instanceof Locker l) {
                FXComponent.addTo(vBox, "staff-service-request-key-component",
                        new Object[]{ this, lockerSelect });
            }

            keyListScrollPane.setContent(vBox);
            keyListScrollPane.setFitToWidth(true);
            keyListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            keyListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML protected void onBackButton(){
        selectedRequest.setKey(null);
        selectedRequest.setRequest(null);
        try{
            FXRouter.goTo("main-staff-service-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onConfirmButton(){
        if (selectedRequest == null ) {
            errorLabel.setText("Please select a request.");
            return;
        }
        if(selectedRequest.getRequest() == null){
            errorLabel.setText("Please select a request.");
            return;
        }
        locker = lockerZone.findLockerById(selectedRequest.getRequest().getLockerRequestId());
        request = requestList.findRequestByRequestId(selectedRequest.getRequest().getRequestId());
        request.setStatus(1);
        locker.setStartDate(request.getStartDate());
        locker.setEndDate(request.getEndDate());
        locker.setInRequest(false);
        locker.setRequester(request.getRequester());
        locker.setStatus(1);
        if ("Manual".equals(locker.getTypeLocker())) {
            if (selectedRequest.getKey() == null
                    || selectedRequest.getKey().getPassKey() == null
                    || selectedRequest.getKey().getPassKey().isBlank()) {
                errorLabel.setText("Please select a request and passKey ");
                return;
            }
        }
        if(locker.getTypeLocker().equals("Manual")){
            key = lockerZone.findKeyById(selectedRequest.getKey().getPassKey());
            key.setLockerId(locker.getId());
            key.setAvailable(false);
            locker.setPassKey(key.getPassKey());
        }
        request.setPassUsed(locker.getPassKey());
        lockerZone.updateCountLockerList();
        requestListDataSource.writeData(requestList);
        lockerZoneListDataSource.writeData(lockerZoneList);
        selectedRequest.setKey(null);
        selectedRequest.setRequest(null);

        try{
            FXRouter.goTo("main-staff-service-locker-request");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onRejectButton(){
        if (selectedRequest == null ) {
            errorLabel.setText("Please select a request.");
            return;
        }
        if(selectedRequest.getRequest() == null){
            errorLabel.setText("Please select a request.");
            return;
        }

        request = requestList.findRequestByRequestId(selectedRequest.getRequest().getRequestId());
        request.setStatus(-1);
        locker = lockerZone.findLockerById(selectedRequest.getRequest().getLockerRequestId());
        locker.setInRequest(false);
        locker.setRequester("");
        selectedRequest.setKey(null);
        selectedRequest.setRequest(null);
        try{
            requestListDataSource.writeData(requestList);
            lockerZoneListDataSource.writeData(lockerZoneList);
            FXRouter.goTo("main-staff-service-locker-request");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
