package ku.cs.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import ku.cs.models.Account;
import ku.cs.models.AccountList;
import ku.cs.models.Authentication;
import ku.cs.services.AccountListDataSource;
import ku.cs.models.LoginSession;
import ku.cs.services.FXRouter;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;

public class SettingsController {
    private String prevPage;
    @FXML private Label usernameLabel;

    private LoginSession loginSession;
    AccountListDataSource  accountListDataSource;
    AccountList accountList;
    @FXML private ImageView profileImage;
    Account account;


    @FXML public void initialize() {

        prevPage = (String) FXRouter.getData();
        loginSession = LoginSession.getLoginSession();
        usernameLabel.setText(loginSession.getCurrentUsername());
        accountListDataSource = new AccountListDataSource("account-list.json");
        accountList = accountListDataSource.readData();
        account = accountList.findAccountByUsername(loginSession.getCurrentUsername());
        displayProfileImage();
    }

    private void displayProfileImage() {
        profileImage.setFitHeight(120);
        profileImage.setFitWidth(120);
        profileImage.setPreserveRatio(false);
        Circle circle = new Circle(60, 60, 60);
        profileImage.setClip(circle);
        profileImage.setImage(account.getProfileImage());
    }

    @FXML protected void onChangePwd() {
        try{
            FXRouter.goTo("change-password", prevPage);
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onChangeProfile(ActionEvent event) {
        try{
            FileChooser chooser = new FileChooser();
            chooser.setInitialDirectory(new File(System.getProperty("user.dir")));
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("images PNG JPG", "*.png", "*.jpg", "*.jpeg"));
            Node source = (Node) event.getSource();
            File file = chooser.showOpenDialog(source.getScene().getWindow());
            if (file != null) {
                try {
                    File destDir = new File("data/profile/");
                    if (!destDir.exists()) destDir.mkdirs();
                    String[] fileSplit = file.getName().split("\\.");
                    String filename = LocalDate.now() + "_" + System.currentTimeMillis() + "."
                            + fileSplit[fileSplit.length - 1];
                    Path target = FileSystems.getDefault().getPath(
                            destDir.getAbsolutePath() + System.getProperty("file.separator") + filename
                    );
                    String oldPath = account.getProfilePicturePath();
                    if(!oldPath.equals("/images/defaultPfp.jpg")){
                        File oldFile = new File(oldPath);
                        if(oldFile.exists()){
                            oldFile.delete();
                        }
                    }
                    Files.copy(file.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
                    account.changeProfilePicture("data" + File.separator + "profile" + File.separator + filename);
                    profileImage.setImage(new Image(new File(account.getProfilePicturePath()).toURI().toString()));
                    accountListDataSource.writeData(accountList);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML protected void onBack() {
        try {
            FXRouter.goTo(prevPage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }




}
