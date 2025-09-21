package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Key;
import ku.cs.models.Locker;
import ku.cs.models.ManualLocker;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class KeyStaffComponentController implements FXComponent.ComponentController {
    @FXML private Label typeKeyLabel;
    @FXML private Label passKeyLabel;
    @FXML private Label useLockerLabel;
    @FXML private Label statusLockerLabel;

    private Locker locker;
    private ManualLocker manualLocker;
    private Key key;

    @Override
    public void receiveData(Object data){

        if(data instanceof Key k){
            key = k;
        }

        clearKey();
        showKey();
    }
    private void clearKey(){
        typeKeyLabel.setText("");
        passKeyLabel.setText("");
        useLockerLabel.setText("");
        statusLockerLabel.setText("");
    }
    private void showKey(){

        typeKeyLabel.setText(key.getTYPEKEY());
        passKeyLabel.setText(key.getPassKey());
        if (key.getLockerId().isEmpty()) useLockerLabel.setText("-");
        else useLockerLabel.setText(key.getLockerId());
        if (key.isAvaliable()){
            statusLockerLabel.setStyle("-fx-text-fill: red;");
            statusLockerLabel.setText("ใช้งานได้");
        }
        else{
            statusLockerLabel.setStyle("-fx-text-fill: green;");
            statusLockerLabel.setText("กำลังใช้งาน");
        }
    }
}
