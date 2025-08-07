package ku.cs.controllers;

import javafx.fxml.FXML;

import javafx.stage.Stage;
import ku.cs.services.FXRouter;



public class AddLockerController {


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
