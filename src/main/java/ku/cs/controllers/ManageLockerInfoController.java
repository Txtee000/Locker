package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import ku.cs.models.Locker;
import ku.cs.models.ManualLocker;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class ManageLockerInfoController {
    @FXML private Label userLabel;
    @FXML private Label startDateLabel;
    @FXML private Label endDateLabel;
    @FXML private Label typeLockerLabel;
    @FXML private Label typeKeyLabel;
    @FXML private Label sizeLabel;
    @FXML private Label statusLabel;
    @FXML private ImageView itemsView;

    private Locker locker;
    private ManualLocker manualLocker;

    @FXML
    public void initialize(){
        Object data = FXRouter.getData();
        if(data instanceof Locker l){
            locker = l;
            if(l instanceof ManualLocker){
                manualLocker = (ManualLocker) l;
            }else{
                manualLocker = null;
            }

        }
        showLocker();
    }
    private void showLocker(){
        if(locker.getRequester().isEmpty()) userLabel.setText("-");
        else userLabel.setText(locker.getRequester());

        if(locker.getStartDate().isEmpty()) startDateLabel.setText("-");
        else startDateLabel.setText(locker.getStartDate());

        if(locker.getStartDate().isEmpty()) endDateLabel.setText("-");
        else endDateLabel.setText(locker.getEndDate());


        typeLockerLabel.setText(locker.getTypeLocker());
        if (locker instanceof ManualLocker manualLocker) typeKeyLabel.setText(manualLocker.getTypeKey());
        else typeKeyLabel.setText("Digital key");

        sizeLabel.setText(String.valueOf(locker.getSize()));

        if (locker.getStatus() == 0) statusLabel.setText("ว่าง");
        else if(locker.getStatus() == 1) statusLabel.setText("กำลังใช้งาน");
        else statusLabel.setText("ชำรุด");

        itemsView.setImage(null);
    }
    @FXML public void onBackButton(){
        try {
            FXRouter.goTo("main-staff-manage-locker");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }
    @FXML public void onSuspendButton(){

    }
}
