package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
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
    @FXML Label zoneNameLabel;
    @FXML TextField zoneNameTextField;
    @FXML HBox editZoneDialog;
    @FXML HBox deleteZoneDialog;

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
        maintainLabel.setText(String.valueOf(lockerZone.getMaintainLocker()));
    }


    @FXML
    protected void onSaveName() {
        Datasource<LockerZoneList> datasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        LockerZoneList zoneList = datasource.readData();
        if (zoneList.changeZoneName(lockerZone.getZoneName(), zoneNameTextField.getText())) {
            lockerZone.setZoneName(zoneNameTextField.getText());
            displayZone();
            editZoneDialog.setVisible(false);
            datasource.writeData(zoneList);
        }
    }

    @FXML
    protected void onCancel() {
        editZoneDialog.setVisible(false);

    }

    @FXML
    protected void renameZone() {
        editZoneDialog.setVisible(true);
        zoneNameTextField.setText(lockerZone.getZoneName());
    }


    @FXML
    protected void onRemove() {
        deleteZoneDialog.setVisible(true);
    }


    @FXML
    protected void onDeleteConfirm() {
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

    @FXML
    protected void onDeleteCancel() {
        deleteZoneDialog.setVisible(false);
    }
}
