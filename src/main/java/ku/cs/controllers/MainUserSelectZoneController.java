package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import ku.cs.models.Authentication;
import ku.cs.models.LockerZone;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class MainUserSelectZoneController {
    @FXML private Label usernameLabel;
    @FXML private ScrollPane lockerListScollPane;

    @FXML
    public void initialize() {
        usernameLabel.setText(Authentication.currentUsername);
    }
    @FXML
    protected  void onBackButton(){
        try{
            FXRouter.goTo("login");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected  void onLockerRequest(){
        try {
            FXRouter.goTo("user-request-locker");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected  void onLockerInfoButton(){
        try {
            FXRouter.goTo("main-user-info-locker");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onSettingButton() {
        try {
            FXRouter.goTo("settings", "main-user-zone");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
