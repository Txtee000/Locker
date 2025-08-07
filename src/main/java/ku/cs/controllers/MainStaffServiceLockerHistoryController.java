package ku.cs.controllers;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class MainStaffServiceLockerHistoryController {
    @FXML protected void onBackButton(){
        try{
            FXRouter.goTo("main-staff-service-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
