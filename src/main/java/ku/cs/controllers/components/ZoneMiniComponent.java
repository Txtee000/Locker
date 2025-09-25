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


    HashMap<String, Object> datas;

    @Override
    public void receiveData(Object data) {
        datas = (HashMap<String, Object>) data;
        LockerZone zone = (LockerZone) datas.get("zone");
        ArrayList<String> staffZones = (ArrayList<String>) datas.get("staffZones");

        displayZone(zone);



        BooleanProperty toggled = new SimpleBooleanProperty(false);
        toggled.addListener((obs, wasToggled, isNowToggled) -> {
            if (isNowToggled) {
                topPane.setStyle("-fx-opacity: 1;");
                staffZones.add(zone.getZoneName());
            } else {
                topPane.setStyle("-fx-opacity: 0.6;");
                staffZones.remove(zone.getZoneName());
            }
        });

        if ((boolean)datas.get("enable")) {
            toggled.set(!toggled.get());
        }

        topPane.setOnMouseClicked(e -> toggled.set(!toggled.get()));

    }

    private void displayZone(LockerZone zone) {
        zoneNameLabel.setText(zone.getZoneName());
        availableLockerLabel.setText(String.valueOf(zone.getAvailableLocker()));
        unavailableLockerLabel.setText(String.valueOf(zone.getUnavailableLocker()));
        maintainLockerLabel.setText(String.valueOf(zone.getMaintainLocker()));
        totalLockerLabel.setText(String.valueOf(zone.getTotalLocker()));
    }
}
