package ku.cs.controllers;

import javafx.fxml.FXML;

import ku.cs.services.FXRouter;



public class StaffAddLockerController {


    @FXML void onCloseButton(){
        try{
            FXRouter.goTo("main-staff-manage-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML void onConfirmButton(){
        try{
            FXRouter.goTo("main-staff-manage-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
