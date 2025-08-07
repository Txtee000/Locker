package ku.cs.controllers;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class MainStaffServiceLockerController {
    @FXML
    void onLogoutButton(){
        try{
            FXRouter.goTo("login");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML void onGoToManageKey(){
        try{
            FXRouter.goTo("main-staff-manage-key");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML void onGoToManageLocker(){
        try{
            FXRouter.goTo("main-staff-manage-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML void onHistoryLockerButton(){
        try{
            FXRouter.goTo("main-staff-service-locker-history");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML void onSettingButton(){
        try{
            FXRouter.goTo("settings");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML void onRequestButton(){
        try{
            FXRouter.goTo("main-staff-service-locker-request");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
