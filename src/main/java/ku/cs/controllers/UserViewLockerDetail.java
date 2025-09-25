package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import ku.cs.models.*;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import javafx.scene.image.Image;
import java.io.IOException;
import java.util.HashMap;
import java.util.Objects;

public class UserViewLockerDetail {
        @FXML private Label EndDateLabel;
        @FXML private ImageView lockerImageView;
        @FXML private Label idLabel;
        @FXML private StackPane lockerDetailDialog;
        @FXML private Label passLockerLabel;
        @FXML private Label sizeLockerLabel;
        @FXML private Label startDateLabel;
        @FXML private Label typeLockerLabel;
        @FXML private Label usernameLabel;
        @FXML private Label zoneNameLabel;
        HashMap<String,String> lockerDetails;
        public void initialize() {
            Object data = FXRouter.getData();
            lockerDetails = (HashMap<String,String>) data;
            LockerZoneListFileDatasource lockerZoneListFileDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
            LockerZoneList lockerZoneList = lockerZoneListFileDatasource.readData();
            LockerZone zone = lockerZoneList.findZoneByName(lockerDetails.get("zone"));
            Locker locker = zone.findLockerById(Integer.parseInt(lockerDetails.get("id")));

            showDetail(locker);
        }
        @FXML
        void onBackButton(){
            try{
                FXRouter.goTo("main-user-info-locker");
            }catch(IOException e){
                throw new RuntimeException(e);
            }
        }
        private void showDetail(Locker locker) {
            lockerImageView.setImage(new Image("file:"+locker.getItemsPicturePath(),true));
            idLabel.setText(String.valueOf(locker.getId()));
            if(locker instanceof ManualLocker manualLocker){
                passLockerLabel.setText(manualLocker.getTypeKey());
            }else{
                passLockerLabel.setText(locker.getPassKey());
            }
            sizeLockerLabel.setText(String.valueOf(locker.getSize()));
            startDateLabel.setText(locker.getStartDate());
            typeLockerLabel.setText(locker.getTypeLocker());
            usernameLabel.setText(Authentication.currentUsername);
            EndDateLabel.setText(locker.getEndDate());
            zoneNameLabel.setText(lockerDetails.get("zone"));
        }

}
