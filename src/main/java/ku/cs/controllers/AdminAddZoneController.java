package ku.cs.controllers;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class AdminAddZoneController {

    @FXML private void onCancel() {
        try{
            FXRouter.goTo("main-admin-manage-zone");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML private void onConfirm() {

    }
}
