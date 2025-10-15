package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;

import java.util.HashMap;

public class UserOwnLockerComponentController implements FXComponent.ComponentController {

    @FXML private Label idLabel;
    @FXML private Label lockerTypeLabel;
    @FXML private Label typekeyLabel;
    @FXML private Label zoneLabel;
    @FXML private Label sizeLabel;
    @FXML private Label passKeyLabel;

    private HashMap<String, String> lockerDetails;

    @Override
    public void receiveData(Object data){
        lockerDetails = (HashMap<String, String>) data;
        clearLocker();
        showLocker();
    }

    private void clearLocker(){
        idLabel.setText("");
        lockerTypeLabel.setText("");
        typekeyLabel.setText("");
        sizeLabel.setText("");
        zoneLabel.setText("");
        passKeyLabel.setText("");
    }

    private void showLocker(){
        if(lockerDetails != null){
            idLabel.setText(lockerDetails.get("id"));
            lockerTypeLabel.setText(lockerDetails.get("typeLocker"));
            sizeLabel.setText(lockerDetails.get("sizeLocker"));
            zoneLabel.setText(lockerDetails.get("zone"));
            passKeyLabel.setText(lockerDetails.get("passKey"));
            if (lockerDetails.get("typeLocker").equals("Manual")) {
                typekeyLabel.setText(lockerDetails.get("typeKey"));
            }
            else{
                typekeyLabel.setText("Digital key");
            }
        }
    }

    @FXML
    public void onShowLockerButton(){
        try {
            FXRouter.goTo("view-locker-detail",lockerDetails);
        }catch (Exception e){
            e.printStackTrace();
        }
    }



}
