    package ku.cs.controllers.components;

    import javafx.fxml.FXML;
    import javafx.scene.control.Label;
    import javafx.scene.input.MouseEvent;
    import javafx.scene.layout.HBox;
    import ku.cs.controllers.MainStaffServiceLockerHistoryController;
    import ku.cs.models.*;
    import ku.cs.services.AccountListDataSource;
    import ku.cs.services.Datasource;
    import ku.cs.services.FXComponent;
    import ku.cs.services.LockerZoneListFileDatasource;

    import java.util.ArrayList;

    public class StaffServiceLockerHistoryComponentController implements FXComponent.ComponentController {
        @FXML private Label idLockerLabel;
        @FXML private Label typeLockerLabel;
        @FXML private Label typeKeyLabel;
        @FXML private Label sizeLockerLabel;
        @FXML private HBox lockerBox;


        private Locker locker;
        private Datasource<LockerZoneList> lockerZoneListDatasource;
        private Datasource<AccountList> accountDataSource;
        private LockerZoneList lockerZoneList;
        private LockerZone lockerZone;
        private Staff staff;
        private AccountList accountList;

        private LoginSession loginSession;
        private MainStaffServiceLockerHistoryController mainController;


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

            if (data instanceof Object[] arr) {
                mainController = (MainStaffServiceLockerHistoryController) arr[0];
                locker = (Locker) arr[1];
            }
            clearLocker();
            showLocker();
        }


        private void clearLocker(){
            idLockerLabel.setText("");
            typeLockerLabel.setText("");
            typeKeyLabel.setText("");
            sizeLockerLabel.setText("");
        }

        private void showLocker(){
            idLockerLabel.setText(String.valueOf(locker.getId()));
            typeLockerLabel.setText(locker.getTypeLocker());
            if(locker instanceof ManualLocker ml){
                typeKeyLabel.setText(ml.getTypeKey());
            }
            else{
                typeKeyLabel.setText("Digital Key");
            }
            sizeLockerLabel.setText(String.valueOf(locker.getSize()));

        }
        @FXML
        public void onSelectRequest(MouseEvent event){
            if (mainController != null) {
                mainController.highlightSelectedRequester(this);
                mainController.loadKeyForSelectedRequest(locker);
            }
            lockerBox.setStyle(
                    "-fx-background-color: #6E63E5;" +
                            "-fx-background-radius: 20;" +
                            "-fx-background-insets: 0;" );
            idLockerLabel.setStyle("-fx-text-fill: white;");
            typeLockerLabel.setStyle("-fx-text-fill: white;");
            typeKeyLabel.setStyle("-fx-text-fill: white;");
            sizeLockerLabel.setStyle("-fx-text-fill: white;");



        }
        public void resetColor() {
            lockerBox.setStyle("-fx-background-color: -fx-color-surface;");
            lockerBox.setStyle("-fx-background-radius: 20px;");
            idLockerLabel.setStyle("-fx-text-fill: -fx-color-text-primary;");
            typeLockerLabel.setStyle("-fx-text-fill: -fx-color-text-primary;");
            typeKeyLabel.setStyle("-fx-text-fill: -fx-color-text-primary;");
            sizeLockerLabel.setStyle("-fx-text-fill: -fx-color-text-primary;");
        }


    }
