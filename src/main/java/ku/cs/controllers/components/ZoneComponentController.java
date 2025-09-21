package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Account;
import ku.cs.models.LockerZone;
import ku.cs.models.LockerZoneList;
import ku.cs.services.Datasource;
import ku.cs.services.FXComponent;

public class ZoneComponentController implements FXComponent.ComponentController {
    @FXML Label zoneNameLabel;
    @FXML Label availableLabel;
    @FXML Label unAvailableLabel;
    @FXML Label maintainLabel;
    @FXML Label totalLabel;


    LockerZone lockerZone;

    @Override
    public void receiveData(Object data) {
        lockerZone = (LockerZone) data;
        displayZone();
    }

    private void displayZone() {
        zoneNameLabel.setText(lockerZone.getZoneName());
        availableLabel.setText(String.valueOf(lockerZone.getAvailableLocker()));
        unAvailableLabel.setText(String.valueOf(lockerZone.getUnavailableLocker()));
        totalLabel.setText(String.valueOf(lockerZone.getTotalLocker()));
    }
}
