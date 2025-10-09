package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Key;
import ku.cs.models.Locker;
import ku.cs.models.ManualLocker;
import ku.cs.services.FXComponent;

public class StaffManageKeyComponentController implements FXComponent.ComponentController {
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
        if (key.getLockerId() == 0) useLockerLabel.setText("-");
        else useLockerLabel.setText(String.valueOf(key.getLockerId()));
        if (key.isAvailable()){
            statusLockerLabel.setStyle("-fx-text-fill: -fx-color-text-status0;");
            statusLockerLabel.setText("Available");
        }
        else{
            statusLockerLabel.setStyle("-fx-text-fill: -fx-color-text-status1;");
            statusLockerLabel.setText("In Use");
        }
    }
}
