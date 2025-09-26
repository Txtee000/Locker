package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Locker;
import ku.cs.models.LockerZone;
import ku.cs.models.LockerZoneList;
import ku.cs.models.ManualLocker;
import ku.cs.services.Datasource;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;

public class LockerComponentController implements FXComponent.ComponentController {
    @FXML private Label idLabel;
    @FXML private Label typeLockerLabel;
    @FXML private Label typekeyLabel;
    @FXML private Label sizeLockerLabel;
    private Locker locker;
    private ManualLocker manualLocker;
    private HashMap<String, String> lockerDetails;

    @Override
    public void receiveData(Object data){
        lockerDetails = (HashMap<String, String>) data;
        clearLocker();
        showLocker();
    }

    private void clearLocker(){
        idLabel.setText("");
        typeLockerLabel.setText("");
        typekeyLabel.setText("");
        sizeLockerLabel.setText("");
    }
    private void showLocker(){
        if(lockerDetails != null){
            idLabel.setText(lockerDetails.get("id"));
            typeLockerLabel.setText(lockerDetails.get("typeLocker"));
            sizeLockerLabel.setText(lockerDetails.get("sizeLocker"));
            if (lockerDetails.get("typeLocker").equals("Manual")) {
                typekeyLabel.setText(lockerDetails.get("typeKey"));
            }
            else{
                typekeyLabel.setText("Digital key");
            }
        }
    }
    @FXML
    public void onSelectLockerButton(){
        try{
                FXRouter.goTo("user-request-locker",lockerDetails );
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

}
