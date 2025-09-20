package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import ku.cs.models.*;
import ku.cs.services.AccountListDataSource;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;


public class StaffAddKeyController {
    @FXML private RadioButton masterKeyRadio;
    @FXML private RadioButton cableKeyRadio;
    @FXML private TextField givePassKeyTextField ;
    @FXML private Label errorLabel;
    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private Datasource<AccountList>  accountDataSource;

    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;
    private AccountList accountList;
    private Staff staff;

    @FXML
    public void initialize() {
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();
        accountDataSource = new AccountListDataSource("account-list.json");
        accountList = accountDataSource.readData();

        staff = (Staff) accountList.findAccountByUsername(Authentication.currentUsername);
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
            errorLabel.setText("กรุณากรอกข้อมูลให้ครบ");
            return;
        }
        if(givePassKeyTextField.getText().equals("")){
            errorLabel.setText("กรุณากรอกข้อมูลให้ครบ");
            return;
        }
        String typeKey= "";
        String passKey = "";
        if (masterKeyRadio.isSelected()) {
            typeKey = "เเม่กุญเเจ-ลูกกุญเเจ";
            passKey = givePassKeyTextField.getText();
        }
        else if (cableKeyRadio.isSelected()) {
            typeKey = "สายสลิงล็อก";
            passKey = givePassKeyTextField.getText();
        }

        if(lockerZone.isKeyExists(passKey)){
            errorLabel.setText("มีกุญเเจรหัสนี้อยู่เเล้ว");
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
