package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Authentication;
import ku.cs.services.FXRouter;

public class SettingsController {
    private String prevPage;
    @FXML private Label usernameLabel;



    @FXML public void initialize() {
        prevPage = (String) FXRouter.getData();
        usernameLabel.setText(Authentication.currentUsername);
    }

    @FXML protected void onChangePwd() {
        try{
            FXRouter.goTo("change-password", prevPage);
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onBack() {
        try {
            FXRouter.goTo(prevPage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }




}
