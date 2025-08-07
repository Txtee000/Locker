package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class LoginController {


    @FXML protected void loginAdmin() {
        try {
            FXRouter.goTo("main-admin-manage-user");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }

    @FXML protected void loginStaff() {
        try {
            FXRouter.goTo("login-staff");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }

    @FXML protected void loginUser() {
        try {
            FXRouter.goTo("main-user-zone");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }

    @FXML protected void registerButton() {
        try {
            FXRouter.goTo("register");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }

    @FXML protected void onCreditButton() {
        try {
            FXRouter.goTo("credit");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }
}
