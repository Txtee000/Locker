package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import ku.cs.models.LockerZone;
import ku.cs.models.LockerZoneList;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;

public class DebugAddZoneController {

    @FXML private ListView<LockerZone> zoneListView;
    @FXML private TextField zoneTextField;

    private Datasource<LockerZoneList> datasource;
    private LockerZoneList lockerZoneList;
    // staff set ไว้ใช้เเค่ c and z ถ้าเเอดอันอื่นมาจะยังไม่ขึ้น
    public void initialize(){
        datasource = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = datasource.readData();
        showLockerZoneList(lockerZoneList);
        System.out.println("Zones loaded:");
        for (LockerZone z : lockerZoneList.getZoneList()) {
            System.out.println(" - " + z.getZoneName());
        }

    }
    public void showLockerZoneList(LockerZoneList lockerZoneList){
        zoneListView.getItems().clear();
        zoneListView.getItems().addAll(lockerZoneList.getZoneList());
    }
    public void onAddZone(){
        lockerZoneList.addZone(zoneTextField.getText());
        zoneTextField.clear();
        datasource.writeData(lockerZoneList);
        showLockerZoneList(lockerZoneList);
    }
    public void onBackButton(){
        try {
            FXRouter.goTo("main-staff-manage-locker");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
