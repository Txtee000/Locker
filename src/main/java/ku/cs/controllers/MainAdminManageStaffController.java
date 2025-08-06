package ku.cs.controllers;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class MainAdminManageStaffController {

    @FXML private void onBackButton() {
        try{
            FXRouter.goTo("login");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML private void onManageZone() {
        try{
            FXRouter.goTo("main-admin-manage-zone");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML private void onManageUser() {
        try {
            FXRouter.goTo("main-admin-manage-user");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML private void onAddStaff() {
        try {
            FXRouter.goTo("admin-add-staff");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
