package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Authentication;
import ku.cs.models.LoginSession;
import ku.cs.services.FXRouter;

public class SettingsController {
    @FXML private Label usernameLabel;

    private String prevPage;
    private LoginSession loginSession;

    @FXML public void initialize() {
        loginSession = LoginSession.getLoginSession();

        prevPage = (String) FXRouter.getData();
        usernameLabel.setText(loginSession.getCurrentUsername());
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
