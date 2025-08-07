package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class MainStaffManageLockerController {
    @FXML
    void onLogoutButton() {
        try {
            FXRouter.goTo("login");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void onGoToManageKey() {
        try {
            FXRouter.goTo("main-staff-manage-key");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void onGoToServiceLocker() {
        try {
            FXRouter.goTo("main-staff-service-locker");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void onSettingButton() {
        try {
            FXRouter.goTo("settings");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void onAddLockerButton() {
        try {
            FXRouter.goTo("staff-add-locker");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}