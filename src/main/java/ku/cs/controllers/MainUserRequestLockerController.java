package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import ku.cs.models.Authentication;
import ku.cs.services.FXRouter;

import java.io.IOException;
import java.time.LocalDate;

public class MainUserRequestLockerController {
    @FXML private DatePicker startLockerDate;
    @FXML private DatePicker endLockerDate;
    @FXML private Label usernameLabel;

    public void initialize() {
        usernameLabel.setText(Authentication.currentUsername);
    }


    @FXML
    protected void handleStartDate() {
        LocalDate startDate = startLockerDate.getValue();
        System.out.println("startDate: " + startDate);
    }

    @FXML
    protected void handleEndDate() {
        LocalDate endDate = endLockerDate.getValue();
        System.out.println("endDate: " + endDate);
    }
    @FXML
    protected  void onBackButton(){
        try{
            FXRouter.goTo("login");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected void onSettingButton() {
        try {
            FXRouter.goTo("settings", "main-user-zone");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected  void onLockerInfoButton(){
        try {
            FXRouter.goTo("main-user-info-locker");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected  void onServicePointButton(){
        try {
            FXRouter.goTo("main-user-zone");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }
}
