package ku.cs.controllers;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class MainStaffController {
    @FXML void onBackButton(){
        try{
            FXRouter.goTo("login-staff");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
