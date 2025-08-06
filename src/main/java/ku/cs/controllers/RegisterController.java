package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class RegisterController {
    @FXML private Label errorIDLabel;
    @FXML private Label errorFirstNameLabel;
    @FXML private Label errorLastNameLabel;
    @FXML private Label errorPasswordLabel;
    @FXML private Label errorPasswordConfirmLabel;
    @FXML private Label errorEmailLabel;
    @FXML private Label errorPhoneLabel;
    @FXML private Label registerLabel;

    @FXML
    protected  void RegisterButton(){
        try{
            FXRouter.goTo("login");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected  void CancelButton(){
        try{
            FXRouter.goTo("login");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }
}
