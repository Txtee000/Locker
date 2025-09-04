package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Authentication;
import ku.cs.services.FXRouter;

public class MainAdminManageStaffController {
    @FXML private Label usernameLabel;

    @FXML
    public void initialize() {
        usernameLabel.setText(Authentication.currentUsername);
    }

    @FXML protected void onBackButton() {
        try{
            FXRouter.goTo("login");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onManageZone() {
        try{
            FXRouter.goTo("main-admin-manage-zone");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onManageUser() {
        try {
            FXRouter.goTo("main-admin-manage-user");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onAddStaff() {
        try {
            FXRouter.goTo("admin-add-staff");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onSettingButton() {
        try {
            FXRouter.goTo("settings", "main-admin-manage-staff");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
