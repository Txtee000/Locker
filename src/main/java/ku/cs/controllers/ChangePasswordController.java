package ku.cs.controllers;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class ChangePasswordController {
    private String prevPage;
    @FXML public void initialize() {
        prevPage = (String) FXRouter.getData();
    }

    @FXML protected void onBackButtonClick() {
        try {
            FXRouter.goTo("settings",prevPage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML protected void enterChangeNewPassword() {

    }
}
