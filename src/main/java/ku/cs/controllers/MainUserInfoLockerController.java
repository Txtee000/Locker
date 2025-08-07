package ku.cs.controllers;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class MainUserInfoLockerController {
    @FXML
    protected  void onBackButton(){
        try{
            FXRouter.goTo("login");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }
    @FXML
    protected  void onServicePointButton(){
        try {
            FXRouter.goTo("main-user-zone");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onSettingButton() {
        try {
            FXRouter.goTo("settings", "main-user-info-locker");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
