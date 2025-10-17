    package ku.cs.controllers;

    import javafx.event.ActionEvent;
    import javafx.fxml.FXML;
    import javafx.scene.Node;
    import javafx.scene.control.Alert;
    import javafx.scene.control.ButtonType;
    import javafx.scene.control.Label;
    import javafx.scene.image.Image;
    import javafx.scene.image.ImageView;
    import javafx.scene.layout.HBox;
    import javafx.stage.FileChooser;
    import ku.cs.models.*;
    import ku.cs.services.DataSource;
    import ku.cs.services.FXRouter;
    import ku.cs.services.LockerZoneListFileDataSource;

    import java.io.File;
    import java.nio.file.*;

    import java.io.IOException;
    import java.time.LocalDate;
    import java.util.HashMap;

    public class UserViewLockerDetailController {
        @FXML private Label usernameLabel;
        @FXML private Label zoneNameLabel;
        @FXML private Label lockerIDLabel, lockerTypeLabel, keyPasswordLabel, lockerSizeLabel;
        @FXML private Label startDateLabel, startTimeLabel;
        @FXML private Label typeKeyLabel;
        @FXML private Label endDateLabel, endTimeLabel;

        @FXML HBox rootPane;

        @FXML private ImageView lockerImageView;

        private HashMap<String, String> lockerDetails;
        private DataSource<LockerZoneList> lockerZoneListFileDatasource;
        private LockerZoneList lockerZoneList;
        private Locker locker;
        private LockerZone zone;
        private LoginSession loginSession;
        private boolean pendingDefaultImage = false;

        private File pendingProfilePicture;

        public void initialize() {
            loginSession = LoginSession.getLoginSession();
            Object data = FXRouter.getData();
            lockerDetails = (HashMap<String, String>) data;
            loadPersonalSetting();
            lockerZoneListFileDatasource = new LockerZoneListFileDataSource();
            lockerZoneList = lockerZoneListFileDatasource.readData();
            zone = lockerZoneList.findZoneByName(lockerDetails.get("zone"));
            locker = zone.findLockerById(Integer.parseInt(lockerDetails.get("id")));
            showDetail(locker);
        }

        @FXML
        public void onBackButton() {
            try {
                FXRouter.goTo("main-user-info-locker");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        private void loadPersonalSetting() {
            Setting setting = loginSession.getCurrentAccount().getSetting();

            if (setting != null) {
                rootPane.getStylesheets().removeIf(s -> s.contains("theme/"));
                rootPane.getStylesheets().add(getClass().getResource("/css/theme/"+ setting.getTheme() +".css").toExternalForm());

                rootPane.getStylesheets().removeIf(s -> s.contains("fontSize/"));
                rootPane.getStylesheets().add(getClass().getResource("/css/fontSize/"+ setting.getFontSize() +".css").toExternalForm());

                rootPane.getStylesheets().removeIf(s -> s.contains("fontFamily/"));
                rootPane.getStylesheets().add(getClass().getResource("/css/fontFamily/" + setting.getFontFamily() +".css").toExternalForm());
            }

        }


        private void showDetail(Locker locker) {
            if (locker.getItemsPicturePath().startsWith("/images/")) {
                lockerImageView.setImage(new Image(getClass().getResource(locker.getItemsPicturePath()).toExternalForm()));
            } else {
                lockerImageView.setImage(new Image(new File(locker.getItemsPicturePath()).toURI().toString()));
            }
            lockerIDLabel.setText(String.valueOf(locker.getId()));
            if (locker instanceof ManualLocker manualLocker) {
                typeKeyLabel.setText(manualLocker.getTypeKey());
            } else {
                typeKeyLabel.setText("Digital key");
            }
            keyPasswordLabel.setText(locker.getPassKey());
            lockerSizeLabel.setText(String.valueOf(locker.getSize()));
            String[] startDateString = locker.getStartDate().split(" ");
            startDateLabel.setText(startDateString[0]);
            startTimeLabel.setText(startDateString[1]);
            String[] endDateString = locker.getEndDate().split(" ");
            endDateLabel.setText(endDateString[0]);
            endTimeLabel.setText(endDateString[1]);
            lockerTypeLabel.setText(locker.getTypeLocker());
            usernameLabel.setText(loginSession.getCurrentUsername());
            zoneNameLabel.setText(lockerDetails.get("zone"));
        }

        @FXML
        public void onDefault() {
            pendingDefaultImage = true;
            pendingProfilePicture = null;
            lockerImageView.setImage(new Image(getClass().getResource("/images/defaultImageLocker.png").toExternalForm()));
        }

        @FXML
        public void onUpload(ActionEvent event) {
            try {
                FileChooser chooser = new FileChooser();
                chooser.setInitialDirectory(new File(System.getProperty("user.dir")));
                chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("images PNG JPG", "*.png", "*.jpg", "*.jpeg"));
                Node source = (Node) event.getSource();
                File file = chooser.showOpenDialog(source.getScene().getWindow());
                if (file != null) {
                    pendingDefaultImage = false;
                    pendingProfilePicture = file;
                    lockerImageView.setImage(new Image(file.toURI().toString()));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @FXML
        public void onConfirm() {
            try {
                if (pendingDefaultImage) {
                    Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
                    confirm.setTitle("Confirm Default to Image");
                    confirm.setHeaderText("Are you sure?");
                    confirm.setContentText("This will replace your current image with the default image.");
                    var userSelection = confirm.showAndWait();
                    if (userSelection.isPresent() && userSelection.get() == ButtonType.OK) {
                        String oldPath = locker.getItemsPicturePath();
                        if (!oldPath.equals("/images/defaultImageLocker.png")) {
                            File oldFile = new File(oldPath);
                            if (oldFile.exists()) {
                                oldFile.delete();
                            }
                        }
                        locker.changeItemsPicturePath("/images/defaultImageLocker.png");
                        lockerZoneListFileDatasource.writeData(lockerZoneList);
                        lockerImageView.setImage(new Image(getClass().getResource("/images/defaultImageLocker.png").toExternalForm()));
                        pendingDefaultImage = false;
                    }
                    return;
                }
                if (pendingProfilePicture != null) {
                    Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
                    confirm.setTitle("Confirm New Image");
                    confirm.setHeaderText("Are you sure?");
                    confirm.setContentText("This will replace your current image with your current locker image.");
                    var userSelection = confirm.showAndWait();
                    if (userSelection.isPresent() && userSelection.get() == ButtonType.OK) {
                        File destDir = new File("data", "locker");
                        if (!destDir.exists()) destDir.mkdirs();
                        String[] fileSplit = pendingProfilePicture.getName().split("\\.");
                        String filename = LocalDate.now() + "_" + System.currentTimeMillis() + "." + fileSplit[fileSplit.length - 1];
                        Path target = FileSystems.getDefault().getPath(
                                destDir.getAbsolutePath() + System.getProperty("file.separator") + filename
                        );
                        String oldPath = locker.getItemsPicturePath();
                        if (!oldPath.equals("/images/defaultImageLocker.png")) {
                            File oldFile = new File(oldPath);
                            if (oldFile.exists()) {
                                oldFile.delete();
                            }
                        }
                        Files.copy(pendingProfilePicture.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
                        locker.changeItemsPicturePath("data/locker/" + filename);
                        lockerZoneListFileDatasource.writeData(lockerZoneList);
                        lockerImageView.setImage(new Image(pendingProfilePicture.toURI().toString()));
                        pendingProfilePicture = null;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }


        }


    }
