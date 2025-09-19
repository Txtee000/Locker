package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import ku.cs.models.*;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;
import ku.cs.services.StaffListFileDatasource;


public class StaffAddLockerController {
    @FXML private Label idLabel;
    @FXML private Label usernameLabel;
    @FXML private RadioButton digitalRadio;
    @FXML private RadioButton manualRadio;
    @FXML private RadioButton smallSizeRadio;
    @FXML private RadioButton mediumSizeRadio;
    @FXML private RadioButton largeSizeRadio;
    @FXML private Label errorLabel;

    @FXML private Label passKeyDigitalLabel;
    @FXML private TextField givePassKeyTextField;

    @FXML private Label typeKeyLabel;
    @FXML private RadioButton masterKeyRadio;
    @FXML private RadioButton cableKeyRadio;
    private LockerZone lockerZone;
    private Locker locker;
    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private Datasource<StaffList> staffListDatasource;
    private LockerZoneList lockerZoneList;
    private StaffList staffList;

    @FXML
    public void initialize(){
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        staffListDatasource = new StaffListFileDatasource("staff-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();
        staffList = staffListDatasource.readData();

        Staff staff = staffList.findStaffListByUsername(Authentication.currentUsername);
        String zone = staff.getCurrentZone();
        lockerZone = lockerZoneList.findZoneByName(zone);

        for (Staff s : staffList.getStaffList()) {
            System.out.println(s.getUsername() + " -> " + s.getCurrentZone());
        }
        System.out.println("AddLocker sees currentZone = " + staff.getCurrentZone());


        idLabel.setText(Integer.toString(lockerZone.getLockerIdCount()));

        errorLabel.setText("");
        digitalRadio.setSelected(true);
        showDigitalField();
        manualRadio.setOnAction(actionEvent -> showManualField());
        digitalRadio.setOnAction(actionEvent -> showDigitalField());
    }

    private void showManualField(){
        givePassKeyTextField.setVisible(false);
        passKeyDigitalLabel.setVisible(false);
        masterKeyRadio.setVisible(true);
        cableKeyRadio.setVisible(true);
        typeKeyLabel.setVisible(true);
    }
    private void showDigitalField(){
        givePassKeyTextField.setVisible(true);
        passKeyDigitalLabel.setVisible(true);
        masterKeyRadio.setVisible(false);
        cableKeyRadio.setVisible(false);
        typeKeyLabel.setVisible(false);

    }
    @FXML protected void onCloseButton(){

        try{
            FXRouter.goTo("main-staff-manage-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onConfirmButton(){
        // check error
        if (!digitalRadio.isSelected() && !manualRadio.isSelected()){
            errorLabel.setText("กรุณากรอกข้อมูลให้ครบ");
            return;
        }
        if(digitalRadio.isSelected()){
            if(givePassKeyTextField.getText().equals("")){
                errorLabel.setText("กรุณากรอกข้อมูลให้ครบ");
                return;
            }
        }
        if(manualRadio.isSelected()){
            if(!masterKeyRadio.isSelected() && !cableKeyRadio.isSelected()){
                errorLabel.setText("กรุณากรอกข้อมูลให้ครบ");
                return;
            }
        }
        if(!smallSizeRadio.isSelected() && !mediumSizeRadio.isSelected() && !largeSizeRadio.isSelected()){

            errorLabel.setText("กรุณากรอกข้อมูลให้ครบ");
            return;
        }

        String passKey = "";
        String typeKey = "";
        String lockerType ="";
        int lockerSize = 0;
        // หา lockerType
        if (digitalRadio.isSelected()) {
            lockerType = "Digital";
        } else if (manualRadio.isSelected()) {
            lockerType = "Manual";
        }
        // หา sizeLocker
        if (smallSizeRadio.isSelected()) {
            lockerSize = 1;
        } else if (mediumSizeRadio.isSelected()) {
            lockerSize = 2;
        } else if (largeSizeRadio.isSelected()) {
            lockerSize = 3;
        }
        // หาพวก key
        if (digitalRadio.isSelected()) {
             passKey = givePassKeyTextField.getText();
        }
        else if (manualRadio.isSelected()) {
            if(masterKeyRadio.isSelected()) {
                typeKey = "เเม่กุญแจ-ลูกกุญแจ";
            }
            else if(cableKeyRadio.isSelected()) {
                typeKey = "สายสลิง";
            }
        }
        try{
            if(lockerType.equals("Digital")){
                lockerZone.addLocker(lockerSize,lockerType,passKey);
            }
            else if(lockerType.equals("Manual")){
                lockerZone.addLocker(lockerSize,lockerType,typeKey);
            }
            lockerZoneListDatasource.writeData(lockerZoneList);

            FXRouter.goTo("main-staff-manage-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
