package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Authentication;
import ku.cs.services.FXRouter;

public class MainStaffServiceLockerRequestController {
    @FXML protected void onBackButton(){
        try{
            FXRouter.goTo("main-staff-service-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onConfirmButton(){
        try{
            FXRouter.goTo("-");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onRejectButton(){
        try{
            FXRouter.goTo("-");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
