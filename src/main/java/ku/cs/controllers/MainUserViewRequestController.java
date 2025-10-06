package ku.cs.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.Authentication;
import ku.cs.models.LoginSession;
import ku.cs.models.Request;
import ku.cs.models.RequestList;
import ku.cs.services.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;

public class MainUserViewRequestController {
    @FXML private ScrollPane RequestListScrollPane;
    @FXML private Label usernameLabel;
    private Datasource<RequestList> requestListDatasource;
    private RequestList requestList;
    @FXML private Circle profileCircle;
    private LoginSession loginSession;
    @FXML
    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        usernameLabel.setText(loginSession.getCurrentUsername());
        displayProfileImage();
        requestListDatasource = new RequestListFileDatasource("request-list.json");
        requestList = requestListDatasource.readData();
        showGrid();
    }
    private void displayProfileImage() {
        profileCircle.setFill(new ImagePattern(loginSession.getCurrentAccount().getProfileImage()));
    }
    private void showGrid(){
        try{
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            for(Request request : requestList.getRequestList()){
                if(request.getRequester().equals(loginSession.getCurrentUsername())){
                    FXComponent.addTo(vBox,"request-component",request);
                }
            }
            RequestListScrollPane.setContent(vBox);
            RequestListScrollPane.setFitToWidth(true);
            RequestListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
            RequestListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    @FXML
    void onBackButton(){
        try{
            loginSession.removeLoginSession();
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
    @FXML protected void onSetting() {
        try {
            FXRouter.goTo("settings", "main-user-zone");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
