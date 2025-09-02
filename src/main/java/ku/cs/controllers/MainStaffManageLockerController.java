package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Authentication;
import ku.cs.services.FXRouter;

public class MainStaffManageLockerController {
    @FXML private Label usernameLabel;

    @FXML
    public void initialize() {
        usernameLabel.setText(Authentication.currentUsername);
    }

    @FXML protected void onLogoutButton() {
        try {
            FXRouter.goTo("login");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onGoToManageKey() {
        try {
            FXRouter.goTo("main-staff-manage-key");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onGoToServiceLocker() {
        try {
            FXRouter.goTo("main-staff-service-locker");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onSettingButton() {
        try {
            FXRouter.goTo("settings", "main-staff-manage-locker");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onAddLockerButton() {
        try {
            FXRouter.goTo("staff-add-locker");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}