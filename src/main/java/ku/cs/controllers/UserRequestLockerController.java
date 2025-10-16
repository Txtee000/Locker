package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import ku.cs.models.*;
import ku.cs.services.DataSource;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDataSource;
import ku.cs.services.RequestListFileDataSource;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;


public class UserRequestLockerController {

    @FXML private DatePicker startLockerDate;
    @FXML private DatePicker endLockerDate;

    @FXML private ComboBox<String> startHour;
    @FXML private ComboBox<String> endHour;
    @FXML private ComboBox<String> startMinute;
    @FXML private ComboBox<String> endMinute;

    @FXML private HBox rootPane;
    @FXML private Label usernameLabel;
    @FXML private Label dateStartLabel;
    @FXML private Label zoneLabel;
    @FXML private Label lockerIDLabel;
    @FXML private Label lockerTypeLabel;
    @FXML private Label keyTypeLabel;
    @FXML private Label lockerSizeLabel;
    @FXML private Label hourStartLabel;
    @FXML private Label minuteStartLabel;
    @FXML private Label hourEndLabel, minuteEndLabel,dateEndLabel;
    @FXML private Label errorStartDate;
    @FXML private Label errorEndDate;
    @FXML private Label errorStartTime;
    @FXML private Label errorEndTime;
    @FXML private Label timeStartLabel;
    @FXML private Label spiltStart;
    @FXML private Label spiltEnd;
    @FXML private Label timeEndLabel;

    private boolean checkInputError;
    private RequestList requestList;
    private DataSource<RequestList> requestListDataSource;
    private HashMap<String,String> lockerDetails;

    private LoginSession loginSession;

    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        Object data = FXRouter.getData();
        usernameLabel.setText(loginSession.getCurrentUsername());
        timeStartLabel.setVisible(false);
        timeEndLabel.setVisible(false);
        spiltStart.setVisible(false);
        spiltEnd.setVisible(false);
        dateStartLabel.setText("");
        hourStartLabel.setText("");
        minuteStartLabel.setText("");
        dateEndLabel.setText("");
        hourEndLabel.setText("");
        minuteEndLabel.setText("");
        lockerDetails = (HashMap<String,String>) data;
        loadPersonalSetting();
        requestListDataSource = new RequestListFileDataSource();
        requestList = requestListDataSource.readData();
        zoneLabel.setText(lockerDetails.get("zone"));
        lockerIDLabel.setText(lockerDetails.get("id"));
        lockerTypeLabel.setText(lockerDetails.get("typeLocker"));
        lockerSizeLabel.setText(lockerDetails.get("sizeLocker"));
        if(lockerDetails.get("typeLocker").equals("Manual")){
            keyTypeLabel.setText(lockerDetails.get("typeKey"));
        }else{
            keyTypeLabel.setText("Digital key");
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
            requestListDataSource.writeData(requestList);
            updateLocker();
            try{
                FXRouter.goTo("main-user-view-request");
            }catch(IOException e){
                throw new RuntimeException(e);
            }
        }
    }

    private  void updateLocker(){
        LockerZoneListFileDataSource lockerZoneListFileDatasource = new LockerZoneListFileDataSource();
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

    @FXML private void startLockerDateDatePicker(){
        dateStartLabel.setText(startLockerDate.getValue().toString());}

    @FXML private void startHourComboBox(){
        if(startHour.getValue() != null) {
            hourStartLabel.setText(startHour.getValue());
            spiltStart.setVisible(true);
            timeStartLabel.setVisible(true);
        }else{
            hourStartLabel.setText("");
        }
    }

    @FXML private void endLockerDateDatePicker(){dateEndLabel.setText(endLockerDate.getValue().toString());}

    @FXML private void endHourComboBox() {
        if (endHour.getValue() != null) {
            hourEndLabel.setText(endHour.getValue());
            spiltEnd.setVisible(true);
            timeEndLabel.setVisible(true);
        }else{
            hourEndLabel.setText("");
        }
    }

    @FXML private void endMinuteComboBox() {
        if (endMinute.getValue() != null) {
            minuteEndLabel.setText(endMinute.getValue());
            spiltEnd.setVisible(true);
            timeEndLabel.setVisible(true);
        }else{
            minuteEndLabel.setText("");
        }
    }

    @FXML private  void startMinuteComboBox(){
        if (startMinute.getValue() != null) {
            minuteStartLabel.setText(startMinute.getValue());
            startHour.setVisible(true);
            timeStartLabel.setVisible(true);
        }else{
            minuteStartLabel.setText("");
        }

    }


    @FXML
    public  void OnCancel(){
        try {
            FXRouter.goTo("main-user-zone");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    private boolean checkInputTextField(LocalDate startDate, LocalDate endDate,
                                        String startHourValue,String endHourValue,
                                        String startMinuteValue,String endMinuteValue){
        boolean checkInput = true;
        errorStartDate.setText("");
        errorEndDate.setText("");
        errorStartTime.setText("");
        errorEndTime.setText("");
        if(startDate==null){
            errorStartDate.setText("Please select the start date.");
            checkInput = false;
        }

        if(endDate==null){
            errorEndDate.setText("Please select the end date.");
            checkInput = false;
        }

        if(startHourValue==null || startMinuteValue==null){
            errorStartTime.setText("Please select the start time.");
            checkInput = false;
        }

        if(endHourValue==null || endMinuteValue==null){
            errorEndTime.setText("Please select the end time.");
            checkInput = false;
        }

        if(!checkInput){return false;}

        LocalDateTime startDateTime = LocalDateTime.of(startDate, LocalTime.of(Integer.parseInt(startHourValue),Integer.parseInt(startMinuteValue)));
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime endDateTime = LocalDateTime.of(endDate, LocalTime.of(Integer.parseInt(endHourValue),Integer.parseInt(endMinuteValue)));

        if (endDateTime.isBefore(now)) {
            errorEndTime.setText("The end time cannot be in the past.");
            errorEndDate.setText("The end date cannot be in the past.");
            checkInput = false;
        }

        if(startDateTime.isBefore(now)){
            errorStartTime.setText("The start time cannot be in the past.");
            errorStartDate.setText("The start date cannot be in the past.");
            checkInput = false;
        }

        if(endDateTime.isBefore(startDateTime) || startDateTime.isAfter(endDateTime)){
            errorEndTime.setText("The end time must be later than the start time.");
            errorEndDate.setText("The end date must be later than the start date.");
            checkInput = false;
        }

        Duration duration = Duration.between(now, startDateTime);
        long days =  duration.toDays();
        if(days > 3){
            errorStartDate.setText("Cannot book more than 3 days in advance.");
            checkInput = false;
        }
        return checkInput;
    }

}
