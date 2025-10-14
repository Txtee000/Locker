package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.ArrayList;

public class MainUserViewRequestController {
    @FXML private ScrollPane RequestListScrollPane;
    @FXML private Label usernameLabel;
    @FXML private ComboBox<String> setupStatus;
    @FXML private Circle profileCircle;

    private Datasource<RequestList> requestListDatasource;
    private RequestList requestList;
    private LoginSession loginSession;

    @FXML private HBox rootPane;

    @FXML
    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        usernameLabel.setText(loginSession.getCurrentUsername());
        displayProfileImage();
        loadPersonalSetting();
        requestListDatasource = new RequestListFileDatasource("request-list.json");
        requestList = requestListDatasource.readData();

        setupStatusCombo();
        showGrid(getAllUserRequests());
    }

    private void displayProfileImage() {
        profileCircle.setFill(new ImagePattern(loginSession.getCurrentAccount().getProfileImage()));
    }

    private void loadPersonalSetting() {
        Setting setting = loginSession.getCurrentAccount().getSetting();

        if (setting != null) {
            rootPane.getStylesheets().removeIf(s -> s.contains("theme/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/theme/"+ setting.getTheme() +".css").toExternalForm());

            rootPane.getStylesheets().removeIf(s -> s.contains("fontSize/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontSize/"+ setting.getFontSize() +".css").toExternalForm());

            rootPane.getStylesheets().removeIf(s -> s.contains("fontStyle/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontStyle/"+ setting.getFontStyle() +".css").toExternalForm());
        }

    }

    private ArrayList<Request> getAllUserRequests() {
        ArrayList<Request> requests = new ArrayList<>();
        for(Request request : requestList.getRequestList()){
            if(request.getRequester().equals(loginSession.getCurrentUsername())){
                requests.add(request);
            }
        }
        return requests;
    }

    private void setupStatusCombo(){
        setupStatus.getItems().addAll("ALL","Pending","Approved","Rejected","Expired");
        setupStatus.setValue("ALL");
        setupStatus.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    if(newVal==null){
                        return;
                    }
                    ArrayList<Request> userRequests = getAllUserRequests();

                    ArrayList<Request> filter =  new ArrayList<>();
                    if((newVal.equals("ALL"))){
                        filter = userRequests;
                    }
                    if((newVal.equals("Pending"))){
                        filter = requestList.filterRequestStatus(userRequests,0);
                    }
                    if((newVal.equals("Approved"))){
                        filter = requestList.filterRequestStatus(userRequests,1);
                    }
                    if((newVal.equals("Rejected"))){
                        filter = requestList.filterRequestStatus(userRequests,-1);
                    }
                    if((newVal.equals("Expired"))){
                        filter = requestList.filterRequestStatus(userRequests,-2);
                    }
                    showGrid(filter);
                });
    }

    private void showGrid(ArrayList<Request> requests){
        try{
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            vBox.setPadding(new Insets(10, 15, 10, 15));
            for(Request request : requests){
                    FXComponent.addTo(vBox,"request-component",request);
            }
            RequestListScrollPane.setContent(vBox);
            RequestListScrollPane.setFitToWidth(true);
            RequestListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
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
