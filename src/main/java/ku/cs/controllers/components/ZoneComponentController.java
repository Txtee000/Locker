package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import ku.cs.models.AccountList;
import ku.cs.models.LockerZone;
import ku.cs.models.LockerZoneList;
import ku.cs.models.RequestList;
import ku.cs.services.*;

public class ZoneComponentController implements FXComponent.ComponentController {
    @FXML private  Label availableLabel;
    @FXML private  Label unAvailableLabel;
    @FXML private  Label maintainLabel;
    @FXML private  Label totalLabel;
    @FXML private  Label zoneNameLabel;
    @FXML private  TextField zoneNameTextField;
    @FXML private  HBox editZoneDialog;
    @FXML private  HBox deleteZoneDialog;

    @FXML private Label changeNameErrorLabel;
    @FXML private Label deleteZoneLabel;

    private LockerZone lockerZone;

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


    private boolean inputValidation() {
        DataSource<LockerZoneList> datasource = new LockerZoneListFileDataSource();
        LockerZoneList zoneList = datasource.readData();

        if (zoneNameTextField.getText().equals("")) {
            changeNameErrorLabel.setText("Please enter the zone name.");
            return false;
        } else if (zoneList.findZoneByName(zoneNameTextField.getText()) != null) {
            changeNameErrorLabel.setText("This zone already exists.");
            return false;
        } else if (zoneNameTextField.getText().trim().length() > 30) {
            changeNameErrorLabel.setText("Name must be 30 characters or fewer.");
            return false;
        }

        return true;
    }

    @FXML
    protected void onSaveName() {
        DataSource<LockerZoneList> lockerZoneListFileDataSource = new LockerZoneListFileDataSource();
        DataSource<AccountList> datasourceAccountList = new AccountListDataSource();
        LockerZoneList zoneList = lockerZoneListFileDataSource.readData();
        AccountList accountList = datasourceAccountList.readData();


        if (zoneNameTextField.getText().trim().equals(lockerZone.getZoneName())) {
            editZoneDialog.setVisible(false);
        } else if (inputValidation() && zoneList.changeZoneName(lockerZone.getZoneName(), zoneNameTextField.getText().trim())) {
            accountList.updateStaffServiceZone(lockerZone.getZoneName(),  zoneNameTextField.getText().trim());
            lockerZone.setZoneName(zoneNameTextField.getText().trim());
            displayZone();
            editZoneDialog.setVisible(false);
            lockerZoneListFileDataSource.writeData(zoneList);
            datasourceAccountList.writeData(accountList);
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
        changeNameErrorLabel.setText("");
    }


    @FXML
    protected void onRemove() {
        deleteZoneLabel.setText("Are you sure you want to delete this zone?");
        deleteZoneLabel.setStyle("-fx-text-fill: white;");
        deleteZoneDialog.setVisible(true);
    }


    @FXML
    protected void onDeleteConfirm() {
        try {
            if (lockerZone.getUnavailableLocker() == 0) {
                DataSource<LockerZoneList> dataSourceLockerZone = new LockerZoneListFileDataSource();
                DataSource<RequestList> dataSourceRequestList = new RequestListFileDataSource();
                DataSource<AccountList> datasourceAccountList = new AccountListDataSource();
                RequestList requestList = dataSourceRequestList.readData();
                LockerZoneList zoneList = dataSourceLockerZone.readData();
                AccountList accountList = datasourceAccountList.readData();

                requestList.rejectAllPendingRequests(lockerZone.getZoneName());
                zoneList.removeZoneByName(lockerZone.getZoneName());
                accountList.removeZoneFromStaff(lockerZone.getZoneName());

                dataSourceRequestList.writeData(requestList);
                dataSourceLockerZone.writeData(zoneList);
                datasourceAccountList.writeData(accountList);
                FXRouter.goTo("main-admin-manage-zone");
            } else {
                deleteZoneLabel.setText("Zone can’t be deleted while lockers are in use.");
                deleteZoneLabel.setStyle("-fx-text-fill: red;");
            }

        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected void onDeleteCancel() {
        deleteZoneDialog.setVisible(false);
    }
}
