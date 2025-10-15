package ku.cs.controllers.components;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;
import ku.cs.controllers.MainUserInfoLockerController;
import ku.cs.models.Locker;
import ku.cs.models.LockerZone;
import ku.cs.models.LockerZoneList;
import ku.cs.models.ManualLocker;
import ku.cs.services.Datasource;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;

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
