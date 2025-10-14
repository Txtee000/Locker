package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import ku.cs.models.*;
import ku.cs.services.AccountListDataSource;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;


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
    @FXML private StackPane rootPane;


    @FXML private Label typeKeyLabel;
    @FXML private RadioButton masterKeyRadio;
    @FXML private RadioButton cableKeyRadio;
    private LockerZone lockerZone;
    private Locker locker;
    private Datasource<LockerZoneList> lockerZoneListDatasource;
    private Datasource<AccountList>  accountDataSource;
    private LockerZoneList lockerZoneList;
    private AccountList accountList;

    private LoginSession loginSession;

    @FXML
    public void initialize(){

        loginSession = LoginSession.getLoginSession();
        loadPersonalSetting();
        lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        accountDataSource = new AccountListDataSource("account-list.json");
        lockerZoneList = lockerZoneListDatasource.readData();
        accountList = accountDataSource.readData();

        Staff staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
        String zone = staff.getCurrentZone();
        lockerZone = lockerZoneList.findZoneByName(zone);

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
    @FXML protected void onBackButton(){

        try{
            FXRouter.goTo("main-staff-manage-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onConfirmButton(){
        // check error
        if (!digitalRadio.isSelected() && !manualRadio.isSelected()){
            errorLabel.setText("Please fill in all the required information.");
            return;
        }
        if(digitalRadio.isSelected()){
            if(givePassKeyTextField.getText().equals("")){
                errorLabel.setText("Please fill in all the required information.\n");
                return;
            }
        }
        if(manualRadio.isSelected()){
            if(!masterKeyRadio.isSelected() && !cableKeyRadio.isSelected()){
                errorLabel.setText("Please fill in all the required information.\n");
                return;
            }
        }
        if(!smallSizeRadio.isSelected() && !mediumSizeRadio.isSelected() && !largeSizeRadio.isSelected()){

            errorLabel.setText("Please fill in all the required information.\n");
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
                typeKey = "Master Key";
            }
            else if(cableKeyRadio.isSelected()) {
                typeKey = "Cable Key";
            }
        }
        try{
            if(lockerType.equals("Digital")){
                lockerZone.addLocker(lockerSize,lockerType,passKey);
            }
            else if(lockerType.equals("Manual")){
                lockerZone.addLocker(lockerSize,lockerType,typeKey);
            }
            lockerZone.updateCountLockerList();
            lockerZoneListDatasource.writeData(lockerZoneList);

            FXRouter.goTo("main-staff-manage-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
