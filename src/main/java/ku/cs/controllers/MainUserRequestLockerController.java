package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import ku.cs.models.*;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;
import ku.cs.services.RequestListFileDatasource;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;


public class MainUserRequestLockerController {
    @FXML private DatePicker startLockerDate;
    @FXML private DatePicker endLockerDate;
    @FXML private Label usernameLabel;
    @FXML private ComboBox<String> startHour;
    @FXML private ComboBox<String> endHour;
    @FXML private ComboBox<String> startMinute;
    @FXML private ComboBox<String> endMinute;
    @FXML private Label idLabel;
    @FXML private Label typeLockerLabel;
    @FXML private Label typekeyLabel;
    @FXML private Label sizeLockerLabel;
    @FXML private Label errorStartDate;
    @FXML private Label errorEndDate;
    @FXML private Label errorStartTime;
    @FXML private Label errorEndTime;
    private  boolean checkInputError;
    private RequestList requestList;
    private Datasource<RequestList> datasourceRequest;
    private Locker locker;
    private ManualLocker manualLocker;
    private HashMap<String,String> lockerDetails;

    private LoginSession loginSession;

    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        Object data = FXRouter.getData();
        lockerDetails = (HashMap<String,String>) data;
        datasourceRequest = new RequestListFileDatasource("request-list.json");
        requestList = datasourceRequest.readData();

        usernameLabel.setText(loginSession.getCurrentUsername());
        idLabel.setText(lockerDetails.get("id"));
        typeLockerLabel.setText(lockerDetails.get("typeLocker"));
        sizeLockerLabel.setText(lockerDetails.get("sizeLocker"));
        if(lockerDetails.get("typeLocker").equals("Manual")){
            typekeyLabel.setText(lockerDetails.get("typeKey"));
        }else{
            typekeyLabel.setText("Digital key");
        }
        for(int i=0;i<24;i++){
            String hour = String.format("%02d", i);
            startHour.getItems().add(hour);
            endHour.getItems().add(hour);
        }
        for(int i=0;i<60;i++){
            String minute = String.format("%02d", i);
            startMinute.getItems().add(minute);
            endMinute.getItems().add(minute);
        }
        errorStartDate.setText("");
        errorEndDate.setText("");
        errorStartTime.setText("");
        errorEndTime.setText("");
    }

    @FXML
    protected void OnRequestLocker(){
        LocalDate startDate = startLockerDate.getValue();
        LocalDate endDate = endLockerDate.getValue();
        String startHourValue = startHour.getValue();
        String endHourValue = endHour.getValue();
        String startMinuteValue = startMinute.getValue();
        String endMinuteValue = endMinute.getValue();
        String start = startDate + " " + startHourValue + ":" + startMinuteValue;
        String end = endDate + " " + endHourValue + ":" + endMinuteValue;
        checkInputError = checkInputTextField(startDate, endDate, startHourValue, endHourValue, startMinuteValue, endMinuteValue);
        if(checkInputError){
            requestList.addRequest(Integer.parseInt(lockerDetails.get("id")),lockerDetails.get("zone"),loginSession.getCurrentUsername(),start,end);
            datasourceRequest.writeData(requestList);
            updateLocker();
            try{
                FXRouter.goTo("main-user-view-request");
            }catch(IOException e){
                throw new RuntimeException(e);
            }
        }
    }
    private  void updateLocker(){
        LockerZoneListFileDatasource lockerZoneListFileDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        LockerZoneList zoneList = lockerZoneListFileDatasource.readData();
        LockerZone selectZone = zoneList.findZoneByName(lockerDetails.get("zone"));
        if(selectZone!=null){
            for(Locker locker: selectZone.getLockerList()){
                if(locker.getId() == Integer.parseInt(lockerDetails.get("id"))){
                    locker.setRequester(loginSession.getCurrentUsername());
                    locker.setInRequest(true);
                    locker.setStartDate("");
                    locker.setEndDate("");
                    lockerZoneListFileDatasource.writeData(zoneList);
                }
            }
        }

    }
    @FXML
    void OnCancel(){
        try {
            FXRouter.goTo("main-user-zone");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }
    @FXML
    void OnInfoRequestButton() {
        try {
            FXRouter.goTo("main-user-view-request");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }
    public boolean checkInputTextField(LocalDate startDate, LocalDate endDate,
                                        String startHourValue,String endHourValue,
                                        String startMinuteValue,String endMinuteValue){
        boolean checkInput = true;
        errorStartDate.setText("");
        errorEndDate.setText("");
        errorStartTime.setText("");
        errorEndTime.setText("");
        if(startDate==null){errorStartDate.setText("กรอกวันที่ในการเริ่มใช้บริการ");checkInput = false;}
        else if(startDate.isBefore(LocalDate.now())){errorStartDate.setText("วันที่ในการเริ่มใช้บริการไม่ถูกต้อง");checkInput = false;}

        if(endDate==null){errorEndDate.setText("กรอกวันที่สิ้นสุดการใช้บริการ");checkInput = false;}
        else if(endDate.isBefore(LocalDate.now())){errorEndDate.setText("วันที่สิ้นสุดการใช้บริการไม่ถูกต้อง");checkInput = false;}

        if(startDate!=null && endDate !=null){
            if(startDate.isAfter(endDate)){
                errorStartDate.setText("วันที่เริ่มต้องไม่เกินวันที่สิ้นสุด");
                checkInput = false;
            }
        }
        if(startHourValue==null || startMinuteValue==null){errorStartTime.setText("กรอกเวลาในการเริ่มใช้บริการ");checkInput = false;}
        if(endHourValue==null || endMinuteValue==null){errorEndTime.setText("กรอกเวลาในการสิ้นสุดการใช้บริการ");checkInput = false;}

        return checkInput;
    }

    @FXML
    protected  void onBackButton(){
        try{
            loginSession.logout();
            FXRouter.goTo("login");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected void onSettingButton() {
        try {
            FXRouter.goTo("settings", "main-user-zone");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected  void onLockerInfoButton(){
        try {
            FXRouter.goTo("main-user-info-locker");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected  void onServicePointButton(){
        try {
            FXRouter.goTo("main-user-zone");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }
}
