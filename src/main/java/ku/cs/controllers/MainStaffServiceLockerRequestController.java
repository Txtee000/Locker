package ku.cs.controllers;

import javafx.fxml.FXML;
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

    private Datasource<AccountList> accountDataSource;
    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private Datasource<RequestList> requestListDatasource;
    private AccountList accountList;
    private RequestList requestList;
    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;
    private Locker locker;
    private Request request;
    private ArrayList<Key> keyList;
    private Key key;

    private LoginSession loginSession;
    private SelectedRequest selectedRequest;
    private StaffServiceRequesterComponentController lastSelectedRequester;
    private StaffServiceRequestKeyComponentController lastSelectedKey;



    @FXML public void initialize(){
        loginSession = LoginSession.getLoginSession();
        selectedRequest = SelectedRequest.getSelectRequest();


        accountDataSource = new AccountListDataSource("account-list.json");
        accountList = accountDataSource.readData();
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();
        requestListDatasource = new RequestListFileDatasource("request-list.json");
        requestList = requestListDatasource.readData();

        Staff staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
        String zone = staff.getCurrentZone();
        lockerZone = lockerZoneList.findZoneByName(zone);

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

    @FXML private void showGridRequest(RequestList requestList){
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            ArrayList<Request> requests = new ArrayList();
            requests.addAll(requestList.getRequestList());
            for (Request request : requests) {
                if(request.getStatus() == 0 && request.getLockerRequestZone().equals(lockerZone.getZoneName())){
                    FXComponent.addTo(vBox, "staff-service-requester-component", new Object[]{this, request});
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
    @FXML private void showGridKey(Request selectedRequest) {
        try {
            Locker lockerSelect = lockerZone.findLockerById(selectedRequest.getLockerRequestId());
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            ArrayList<Key> keyList = lockerZone.getKeyList();

            if (lockerSelect instanceof ManualLocker ml) {
                for (Key key : keyList) {
                    if (key.getTYPEKEY().equals(ml.getTypeKey())) {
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
        try{
            FXRouter.goTo("main-staff-service-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onConfirmButton(){

        locker = lockerZone.findLockerById(selectedRequest.getRequest().getLockerRequestId());
        request = requestList.findRequest(selectedRequest.getRequest().getLockerRequestId());
        request.setStatus(1);
        locker.setStartDate(request.getStartDate());
        locker.setEndDate(request.getEndDate());
        locker.setInRequest(false);
        locker.setStatus(1);
        if(locker.getTypeLocker().equals("Manual")){
            key = lockerZone.findKeyById(selectedRequest.getKey().getPassKey());
            key.setLockerId(locker.getId());
            key.setAvailable(false);
            locker.setPassKey(key.getPassKey());
        }
        request.setPassUsed(locker.getPassKey());
        requestListDatasource.writeData(requestList);
        lockerZoneListDatasource.writeData(lockerZoneList);

        try{
            FXRouter.goTo("main-staff-service-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onRejectButton(){
        request = requestList.findRequest(selectedRequest.getRequest().getLockerRequestId());
        request.setStatus(-1);
        try{
            requestListDatasource.writeData(requestList);
            FXRouter.goTo("main-staff-service-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
