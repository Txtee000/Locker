    package ku.cs.controllers.components;

    import javafx.fxml.FXML;
    import javafx.scene.control.Button;
    import javafx.scene.control.Label;
    import javafx.scene.input.MouseEvent;
    import javafx.scene.layout.HBox;
    import ku.cs.controllers.MainStaffServiceLockerRequestController;
    import ku.cs.models.*;
    import ku.cs.services.*;

    import java.time.LocalDateTime;
    import java.time.format.DateTimeFormatter;
    import java.time.temporal.ChronoUnit;
    import java.util.ArrayList;

    public class StaffServiceRequestKeyComponentController implements FXComponent.ComponentController {
        @FXML private Label typeKeyLabel;
        @FXML private Label passKeyLabel;
        @FXML private HBox requesterBox;


        private Locker locker;
        private ManualLocker manualLocker;
        private Datasource<LockerZoneList> lockerZoneListDatasource;
        private Datasource<AccountList> accountDataSource;
        private LockerZoneList lockerZoneList;
        private LockerZone lockerZone;
        private Staff staff;
        private AccountList accountList;
        private Key key;

        private static StaffServiceRequestKeyComponentController selectedController;
        private LoginSession loginSession;

        @Override
        public void receiveData(Object data){
            loginSession = LoginSession.getLoginSession();



            lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
            lockerZoneList = lockerZoneListDatasource.readData();
            accountDataSource = new AccountListDataSource("account-list.json");
            accountList = accountDataSource.readData();

            staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
            String zone = staff.getCurrentZone();
            lockerZone = lockerZoneList.findZoneByName(zone);
            ArrayList<Key> keys = lockerZone.getKeyList();

            if(data instanceof Key k ){
                key = k;
                key = lockerZone.findKeyById(key.getPassKey());
            }
            else if(data instanceof Locker l){
                locker = l;
                locker = lockerZone.findLockerById(locker.getId());
            }



            clearLocker();
            showLocker();
        }


        private void clearLocker(){
            typeKeyLabel.setText("");
            passKeyLabel.setText("");
        }

        private void showLocker(){
            if(key != null){
                typeKeyLabel.setText(key.getTYPEKEY());
                passKeyLabel.setText(key.getPassKey());
            }
            else if(locker != null){
                typeKeyLabel.setText("Digital Key");
                passKeyLabel.setText(locker.getPassKey());
            }
        }
        @FXML
        public void onSelectRequest(MouseEvent event){
            if (selectedController != null) {
                selectedController.resetColor();
            }
            requesterBox.setStyle("-fx-background-color: #808080; -fx-background-radius: 20px;");
            selectedController = this;

            MainStaffServiceLockerRequestController.selectedKey = key;
        }
        private void resetColor() {
            requesterBox.setStyle("-fx-background-color: white;");
        }


    }
