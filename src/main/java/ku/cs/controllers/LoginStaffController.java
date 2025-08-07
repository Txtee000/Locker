package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import ku.cs.services.FXRouter;

public class LoginStaffController {
    @FXML private TextField giveCurrentPasswordTextField;
    @FXML private TextField giveNewPasswordTextField;
    @FXML private TextField giveConfirmPasswordTextField;



    @FXML protected void enterChangeNewPassword(){
        try{
            FXRouter.goTo("main-staff-manage-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onBackButtonClick(){
        try{
            FXRouter.goTo("login");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }




}
