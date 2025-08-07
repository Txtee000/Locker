package ku.cs.controllers;

import javafx.fxml.FXML;

import ku.cs.services.FXRouter;



public class StaffAddLockerController {


    @FXML protected void onCloseButton(){
        try{
            FXRouter.goTo("main-staff-manage-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onConfirmButton(){
        try{
            FXRouter.goTo("main-staff-manage-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
