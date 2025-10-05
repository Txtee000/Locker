package ku.cs.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.FileChooser;
import ku.cs.models.*;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;

import java.io.File;
import java.nio.file.*;

import javafx.scene.image.Image;
import java.io.IOException;
import java.time.LocalDate;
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
        LockerZoneListFileDatasource lockerZoneListFileDatasource;
        LockerZoneList lockerZoneList;
        Locker locker;
        LockerZone zone;

        private LoginSession loginSession;

        public void initialize() {
            loginSession = LoginSession.getLoginSession();
            Object data = FXRouter.getData();
            lockerDetails = (HashMap<String,String>) data;
            lockerZoneListFileDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
            lockerZoneList = lockerZoneListFileDatasource.readData();
            zone = lockerZoneList.findZoneByName(lockerDetails.get("zone"));
            locker = zone.findLockerById(Integer.parseInt(lockerDetails.get("id")));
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
            if(locker.getItemsPicturePath().startsWith("/images/")){
                lockerImageView.setImage(new Image(getClass().getResource(locker.getItemsPicturePath()).toExternalForm()));
            }else{
                lockerImageView.setImage(new Image("file:"+locker.getItemsPicturePath(),true));
            }
            idLabel.setText(String.valueOf(locker.getId()));
            if(locker instanceof ManualLocker manualLocker){
                passLockerLabel.setText(manualLocker.getTypeKey());
            }else{
                passLockerLabel.setText(locker.getPassKey());
            }
            sizeLockerLabel.setText(String.valueOf(locker.getSize()));
            startDateLabel.setText(locker.getStartDate());
            typeLockerLabel.setText(locker.getTypeLocker());
            usernameLabel.setText(loginSession.getCurrentUsername());
            EndDateLabel.setText(locker.getEndDate());
            zoneNameLabel.setText(lockerDetails.get("zone"));
        }

        @FXML void onDelete(){
            String oldPath = locker.getItemsPicturePath();
            if(!oldPath.equals("/images/defaultImageLocker.png")){
                File oldFile = new File(oldPath);
                if(oldFile.exists()){
                    oldFile.delete();
                }
            }
            locker.changeItemsPicturePath("/images/defaultImageLocker.png");
            lockerZoneListFileDatasource.writeData(lockerZoneList);
            lockerImageView.setImage(new Image(getClass().getResource("/images/defaultImageLocker.png").toExternalForm()));
        }
        @FXML
        void onUpload(ActionEvent event){
            try {
                FileChooser chooser = new FileChooser();
                chooser.setInitialDirectory(new File(System.getProperty("user.dir")));
                chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("images PNG JPG", "*.png", "*.jpg", "*.jpeg"));
                Node source = (Node) event.getSource();
                File file = chooser.showOpenDialog(source.getScene().getWindow());
                if (file != null) {
                    try {
                        File destDir = new File("data","locker");
                        if (!destDir.exists()) destDir.mkdirs();
                        String[] fileSplit = file.getName().split("\\.");
                        String filename = LocalDate.now() + "_" + System.currentTimeMillis() + "."
                                + fileSplit[fileSplit.length - 1];
                        Path target = FileSystems.getDefault().getPath(
                                destDir.getAbsolutePath() + System.getProperty("file.separator") + filename
                        );
                        String oldPath = locker.getItemsPicturePath();
                        if(!oldPath.equals("/images/defaultImageLocker.png")){
                            File oldFile = new File(oldPath.replace("\\","/"));
                            if(oldFile.exists()){
                                oldFile.delete();
                            }
                        }
                        Files.copy(file.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
                        locker.changeItemsPicturePath("data/locker/" + filename);
                        lockerImageView.setImage(new Image(new File(locker.getItemsPicturePath()).toURL().toString()));
                        lockerZoneListFileDatasource.writeData(lockerZoneList);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

            }catch (Exception e){
                e.printStackTrace();
            }
        }


}
