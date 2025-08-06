package ku.cs.controllers;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class StaffManageLockerController {
    @FXML void onLogoutButton(){
        try{
            FXRouter.goTo("login-staff");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML void onGoToManageKey(){
        try{
            FXRouter.goTo("staff-manage-key");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML void onGoToServiceLocker(){
        try{
            FXRouter.goTo("staff-service-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML void onSettingButton(){
        try{
            FXRouter.goTo("setting");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML void onAddLockerButton(){
        try{
            FXRouter.goTo("add-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

}
