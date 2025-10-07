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

        private LoginSession loginSession;
        private SelectedRequest selectedRequest;

        private MainStaffServiceLockerRequestController mainController;


        @Override
        public void receiveData(Object data){
            loginSession = LoginSession.getLoginSession();
            selectedRequest = SelectedRequest.getSelectRequest();

            lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
            lockerZoneList = lockerZoneListDatasource.readData();
            accountDataSource = new AccountListDataSource("account-list.json");
            accountList = accountDataSource.readData();

            staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
            String zone = staff.getCurrentZone();
            lockerZone = lockerZoneList.findZoneByName(zone);
            ArrayList<Key> keys = lockerZone.getKeyList();

            if (data instanceof Object[] arr) {
                mainController = (MainStaffServiceLockerRequestController) arr[0];
                if (arr[1] instanceof Key k) {
                    this.key = k;
                } else if (arr[1] instanceof Locker l) {
                    this.locker = l;
                }
            } else if (data instanceof Key k) {
                // เผื่อเรียกแบบเดิม
                this.key = k;
            } else if (data instanceof Locker l) {
                this.locker = l;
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
            if (mainController != null) {
                mainController.highlightSelectedKey(this);

                if (key != null) {
                    selectedRequest.setKey(key);
                } else {
                    selectedRequest.setKey(null);
                }
            }

            requesterBox.setStyle(
                    "-fx-background-color: linear-gradient(to left, rgb(74,63,194), rgb(142,134,240));" +
                            "-fx-background-radius: 20;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 12, 0.15, 0, 2);"+
                    "-fx-background-insets: 0;");
            passKeyLabel.setStyle("-fx-text-fill: white;");
            typeKeyLabel.setStyle("-fx-text-fill: white;");

        }

        public void resetColor() {
            requesterBox.setStyle(
                    "-fx-background-radius: 20;" +
                            "-fx-background-insets: 0;" +
                            "-fx-background-color: white;"
            );
            passKeyLabel.setStyle("-fx-text-fill: black;");
            typeKeyLabel.setStyle("-fx-text-fill: black;");
        }


    }
