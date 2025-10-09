package ku.cs.controllers.components;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import ku.cs.models.LockerZone;
import ku.cs.services.FXComponent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class ZoneMiniComponent  implements FXComponent.ComponentController {
    @FXML Label zoneNameLabel;
    @FXML Label availableLockerLabel;
    @FXML Label unavailableLockerLabel;
    @FXML Label maintainLockerLabel;
    @FXML Label totalLockerLabel;

    @FXML HBox topPane;

    private boolean toggle;
    private HashMap<String, Object> datas;
    private LockerZone zone;
    private ArrayList<String> staffZones;

    @Override
    public void receiveData(Object data) {
        datas = (HashMap<String, Object>) data;
        zone = (LockerZone) datas.get("zone");
        staffZones = (ArrayList<String>) datas.get("staffZones");

        displayZone(zone);

        toggle = false;
        if ((boolean)datas.get("enable")) {
            onToggle();
        }


    }

    private void displayZone(LockerZone zone) {
        zoneNameLabel.setText(zone.getZoneName());
        availableLockerLabel.setText(String.valueOf(zone.getAvailableLocker()));
        unavailableLockerLabel.setText(String.valueOf(zone.getUnavailableLocker()));
        maintainLockerLabel.setText(String.valueOf(zone.getMaintainLocker()));
        totalLockerLabel.setText(String.valueOf(zone.getTotalLocker()));
    }

    @FXML
    protected void onToggle() {
        if (!toggle) {
            topPane.setStyle("-fx-opacity: 1;");
            topPane.setStyle("-fx-border-color: -fx-color-primary;-fx-border-width: 2px;");
            staffZones.remove(zone.getZoneName());
            staffZones.add(zone.getZoneName());
            toggle = true;
        } else {
            topPane.setStyle("-fx-opacity: 0.6;");
            topPane.setStyle("-fx-border-color: -fx-color-border;-fx-border-width: 1px;");
            staffZones.remove(zone.getZoneName());
            toggle = false;
        }
    }
}
