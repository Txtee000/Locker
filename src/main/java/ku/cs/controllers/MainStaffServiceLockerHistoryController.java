package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import ku.cs.controllers.components.StaffServiceLockerHistoryComponentController;
import ku.cs.controllers.components.StaffServiceRequesterComponentController;
import ku.cs.models.*;
import ku.cs.services.*;

import java.util.ArrayList;
import java.util.Collections;

public class MainStaffServiceLockerHistoryController {
    @FXML private ScrollPane selectLockerScrollPane;
    @FXML private ScrollPane historyScrollPane;

    @FXML private VBox rootPane;


    private Datasource<AccountList> accountDataSource;
    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private Datasource<RequestList> requestListDatasource;
    private RequestList requestList;
    private AccountList accountList;
    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;

    private LoginSession loginSession;
    private StaffServiceLockerHistoryComponentController lastSelectedLocker;

    @FXML public void initialize() {
        loginSession = LoginSession.getLoginSession();
        loadPersonalSetting();
        accountDataSource = new AccountListDataSource("account-list.json");
        accountList = accountDataSource.readData();
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();
        requestListDatasource = new RequestListFileDatasource("request-list.json");
        requestList = requestListDatasource.readData();

        Staff staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
        String zone = staff.getCurrentZone();
        lockerZone = lockerZoneList.findZoneByName(zone);

        showGridLocker(lockerZone);
    }
    public void loadKeyForSelectedRequest(Locker locker){
        showGridHistory(locker);
    }
    public void highlightSelectedRequester(StaffServiceLockerHistoryComponentController newSelected) {
        if (lastSelectedLocker != null && lastSelectedLocker != newSelected) {
            lastSelectedLocker.resetColor();
        }

        lastSelectedLocker = newSelected;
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

    @FXML public void showGridHistory(Locker locker){
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            ArrayList<Request> requests = new ArrayList();
            requests.addAll(requestList.getRequestList());
            Collections.reverse(requests);
            for (Request r : requests) {
                if (r.getLockerRequestId() == locker.getId() && r.getLockerRequestZone().equals(lockerZone.getZoneName()) && r.getStatus() == 1){
                    FXComponent.addTo(vBox, "staff-service-usage-history-component", r);

                }
            }

            historyScrollPane.setContent(vBox);
            historyScrollPane.setFitToWidth(true);
            historyScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            historyScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    @FXML private void showGridLocker(LockerZone lockerZone){
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            ArrayList<Locker> lockerList = new ArrayList();
            lockerList.addAll(lockerZone.getLockerList());
            for (Locker locker : lockerList) {
                FXComponent.addTo(vBox, "staff-service-locker-history-component", new Object[]{this, locker});
            }

            selectLockerScrollPane.setContent(vBox);
            selectLockerScrollPane.setFitToWidth(true);
            selectLockerScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            selectLockerScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        }
        catch(Exception e){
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
}
