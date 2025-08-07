package ku.cs.controllers;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class MainStaffServiceLockerController {
    @FXML protected void onLogoutButton(){
        try{
            FXRouter.goTo("login");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onGoToManageKey(){
        try{
            FXRouter.goTo("main-staff-manage-key");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onGoToManageLocker(){
        try{
            FXRouter.goTo("main-staff-manage-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onHistoryLockerButton(){
        try{
            FXRouter.goTo("main-staff-service-locker-history");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onSettingButton(){
        try{
            FXRouter.goTo("settings", "main-staff-service-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onRequestButton(){
        try{
            FXRouter.goTo("main-staff-service-locker-request");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
