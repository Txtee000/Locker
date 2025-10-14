package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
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

    @FXML private StackPane rootPane;

    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private Datasource<AccountList>  accountDataSource;

    private LockerZoneList lockerZoneList;
    private LockerZone lockerZone;
    private AccountList accountList;
    private Staff staff;

    private LoginSession loginSession;

    @FXML
    public void initialize() {

        loginSession = LoginSession.getLoginSession();
        loadPersonalSetting();
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();
        accountDataSource = new AccountListDataSource("account-list.json");
        accountList = accountDataSource.readData();

        staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
        String zone = staff.getCurrentZone();
        lockerZone = lockerZoneList.findZoneByName(zone);

        errorLabel.setText("");
    }

    private void loadPersonalSetting() {
        Setting setting = loginSession.getCurrentAccount().getSetting();

        if (setting != null) {
            rootPane.getStylesheets().removeIf(s -> s.contains("theme/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/theme/"+ setting.getTheme() +".css").toExternalForm());

            rootPane.getStylesheets().removeIf(s -> s.contains("fontSize/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontSize/"+ setting.getFontSize() +".css").toExternalForm());

            rootPane.getStylesheets().removeIf(s -> s.contains("fontStyle/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontStyle/"+ setting.getFontStyle() +".css").toExternalForm());
        }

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
            errorLabel.setText("Please fill in all the required information.");
            return;
        }
        if(givePassKeyTextField.getText().equals("")){
            errorLabel.setText("Please fill in all the required information.\n");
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
