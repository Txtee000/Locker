package ku.cs.controllers;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class MainAdminManageZoneController {
    @FXML private void onBackButton() {
        try{
            FXRouter.goTo("login");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML private void onManageUser() {
        try{
            FXRouter.goTo("main-admin-manage-user");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML private void onManageStaff() {
        try{
            FXRouter.goTo("main-admin-manage-staff");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML private void onAddZone() {
        try{
            FXRouter.goTo("admin-add-zone");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
