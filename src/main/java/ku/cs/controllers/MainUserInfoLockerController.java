package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Authentication;
import ku.cs.services.AuthenticationListFileDatasource;
import ku.cs.services.FXRouter;
import ku.cs.services.UserListDatasource;

import java.io.IOException;

public class MainUserInfoLockerController {
    @FXML private Label usernameLabel;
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
