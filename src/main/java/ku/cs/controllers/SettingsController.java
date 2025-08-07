package ku.cs.controllers;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class SettingsController {
    @FXML protected void onChangePwd() {
        try{
            FXRouter.goTo("change-password");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }




}
