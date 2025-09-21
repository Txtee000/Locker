package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Locker;
import ku.cs.models.ManualLocker;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class StaffServiceLockerComponentController implements FXComponent.ComponentController {
    @FXML private Label idLabel;
    @FXML private Label nameUserLabel;
    @FXML private Label startDateLabel;
    @FXML private Label endDateLabel;
    @FXML private Label durationStatusLabel;

    private Locker locker;
    private ManualLocker manualLocker;

    @Override
    public void receiveData(Object data){
        if(data instanceof Locker l){
            locker = l;
            if(l instanceof ManualLocker){
                manualLocker = (ManualLocker) l;
            }else{
                manualLocker = null;
            }

        }
        clearLocker();
        showLocker();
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
            if(!locker.getStartDate().isEmpty()) startDateLabel.setText(String.valueOf(locker.getStartDate()));
            else startDateLabel.setText("-");
            if(!locker.getEndDate().isEmpty()) endDateLabel.setText(String.valueOf(locker.getEndDate()));
            else endDateLabel.setText("-");

            // --- ใช้ DateTimeFormatter ให้ตรงกับรูปแบบวันที่ที่เก็บใน locker ---
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime now = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
            LocalDateTime end = LocalDateTime.parse(locker.getEndDate(), formatter);

            if(end.isAfter(now) || end.isEqual(now)) {
                durationStatusLabel.setStyle("-fx-text-fill: green;");
                durationStatusLabel.setText("In time");
            }
            else {
                durationStatusLabel.setStyle("-fx-text-fill: red;");
                durationStatusLabel.setText("Expired");
            }
        }
    }
    @FXML
    public void onSelectLockerButton(){
        try{
            if(locker.getTypeLocker().equals("Manual")){
                FXRouter.goTo("manage-locker-info",manualLocker);
            }
            else{
                FXRouter.goTo("manage-locker-info",locker);
            }
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

}
