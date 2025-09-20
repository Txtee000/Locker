package ku.cs.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.MouseEvent;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class MainUserInfoLockerController {

    @FXML
    private ScrollPane LockerListScrollPane;

    @FXML
    private Label usernameLabel;

    @FXML
    void OnInfoRequestButton() {
        try {
            FXRouter.goTo("main-user-view-request");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    void onBackButton() {
        try{
            FXRouter.goTo("login");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
    void onLockerInfoButton() {
        try {
            FXRouter.goTo("main-user-info-locker");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @FXML
        void onServicePointButton() {
            try {
                FXRouter.goTo("main-user-zone");
            }catch(IOException e){
                throw new RuntimeException(e);
            }
    }

}
