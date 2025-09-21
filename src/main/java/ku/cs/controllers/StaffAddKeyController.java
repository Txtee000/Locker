package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import ku.cs.models.*;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;
import ku.cs.services.StaffListFileDatasource;


public class StaffAddKeyController {
    @FXML private RadioButton masterKeyRadio;
    @FXML private RadioButton cableKeyRadio;
    @FXML private TextField givePassKeyTextField ;
    @FXML private Label errorLabel;
    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private Datasource<StaffList>  staffListDatasource;

    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;
    private StaffList staffList;
    private Staff staff;

    @FXML
    public void initialize() {
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();
        staffListDatasource = new StaffListFileDatasource("staff-list.json");
        staffList = staffListDatasource.readData();

        staff = staffList.findStaffListByUsername(Authentication.currentUsername);
        String zone = staff.getCurrentZone();
        lockerZone = lockerZoneList.findZoneByName(zone);

        errorLabel.setText("");
    }

    @FXML protected void onBackButton() {
        try{
            FXRouter.goTo("main-staff-manage-key");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onConfirmButton() {



        if (!masterKeyRadio.isSelected() && !cableKeyRadio.isSelected()) {
            errorLabel.setText("Please fill in all fields.");
            return;
        }
        if(givePassKeyTextField.getText().equals("")){
            errorLabel.setText("Please fill in all fields.");
            return;
        }
        String typeKey= "";
        String passKey = "";
        if (masterKeyRadio.isSelected()) {
            typeKey = "Master Key";
            passKey = givePassKeyTextField.getText();
        }
        else if (cableKeyRadio.isSelected()) {
            typeKey = "Cable Key";
            passKey = givePassKeyTextField.getText();
        }

        if(lockerZone.isKeyExists(passKey)){
            errorLabel.setText("This key already exists.");
            return;
        }
        try{

            lockerZone.addKey(typeKey, passKey);
            lockerZoneListDatasource.writeData(lockerZoneList);
            FXRouter.goTo("main-staff-manage-key");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
