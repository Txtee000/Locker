package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ku.cs.models.LockerZone;
import ku.cs.models.LockerZoneList;
import ku.cs.services.Datasource;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;

public class ZoneComponentController implements FXComponent.ComponentController {
    @FXML Label availableLabel;
    @FXML Label unAvailableLabel;
    @FXML Label maintainLabel;
    @FXML Label totalLabel;
    @FXML Button editButton;
    @FXML TextField zoneNameTextField;
    @FXML Button saveButton;
    @FXML Button cancelButton;

    LockerZone lockerZone;

    @Override
    public void receiveData(Object data) {
        lockerZone = (LockerZone) data;
        displayZone();

        zoneNameTextField.setDisable(true);
        hideEditPanel(false);
    }

    private void displayZone() {
        zoneNameTextField.setText(lockerZone.getZoneName());
        availableLabel.setText(String.valueOf(lockerZone.getAvailableLocker()));
        unAvailableLabel.setText(String.valueOf(lockerZone.getUnavailableLocker()));
        totalLabel.setText(String.valueOf(lockerZone.getTotalLocker()));
    }


    @FXML
    protected void onSaveName() {
        Datasource<LockerZoneList> datasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        LockerZoneList zoneList = datasource.readData();
        if (zoneList.changeZoneName(lockerZone.getZoneName(), zoneNameTextField.getText())) {
            lockerZone.setZoneName(zoneNameTextField.getText());
            hideEditPanel(false);
            datasource.writeData(zoneList);
        }
    }

    @FXML
    protected void onCancel() {
        zoneNameTextField.setText(lockerZone.getZoneName());
        hideEditPanel(false);
    }

    @FXML
    protected void renameZone() {
        hideEditPanel(true);
    }

    private void hideEditPanel(boolean state) {
        editButton.setManaged(!state);
        editButton.setVisible(!state);

        saveButton.setManaged(state);
        saveButton.setVisible(state);

        cancelButton.setManaged(state);
        cancelButton.setVisible(state);

        zoneNameTextField.setDisable(!state);
    }

    @FXML
    protected void onRemove() {
        try {
            Datasource<LockerZoneList> datasource = new LockerZoneListFileDatasource("lockerZone-list.json");
            LockerZoneList zoneList = datasource.readData();
            zoneList.removeZoneByName(lockerZone.getZoneName());
            datasource.writeData(zoneList);
            FXRouter.goTo("main-admin-manage-zone");
        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
