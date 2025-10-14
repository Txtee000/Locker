package ku.cs.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import ku.cs.models.*;
import ku.cs.services.AccountListDataSource;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;

public class SettingsController {

    @FXML private StackPane rootPane;

    private String prevPage;
    @FXML private Label usernameLabel;
    @FXML private Label firstnameLabel;
    @FXML private Label lastnameLabel;
    @FXML private Label changePwErrorLabel;

    @FXML private HBox notChangePwPane;
    @FXML private HBox changePwPane;

    @FXML private PasswordField currentPwField;
    @FXML private PasswordField newPwField;
    @FXML private PasswordField confirmNewPwField;

    @FXML private ComboBox<String> themeComboBox;
    @FXML private ComboBox<String> fontStyleComboBox;

    @FXML private RadioButton smallFontRadioBtn;
    @FXML private RadioButton mediumFontRadioBtn;
    @FXML private RadioButton largeFontRadioBtn;

    private LoginSession loginSession;
    private Datasource<AccountList>  accountListDataSource;
    private AccountList accountList;
    @FXML private ImageView profileImage;
    private Account account;


    @FXML public void initialize() {

        prevPage = (String) FXRouter.getData();
        loginSession = LoginSession.getLoginSession();
        accountListDataSource = new AccountListDataSource("account-list.json");
        accountList = accountListDataSource.readData();
        account = accountList.findAccountByUsername(loginSession.getCurrentUsername());
        displayProfileImage();


        usernameLabel.setText(loginSession.getCurrentUsername());
        firstnameLabel.setText(loginSession.getCurrentAccount().getFirstname());
        lastnameLabel.setText(loginSession.getCurrentAccount().getLastname());

        changePwPane.setVisible(false);
        changePwPane.setManaged(false);

        setUpAppearance();
        loadPersonalSetting();

        changePwErrorLabel.setText("");
    }

    private void setUpAppearance() {

        Setting setting = account.getSetting();

        themeComboBox.getItems().addAll("light", "dark");
        themeComboBox.setValue(setting.getTheme());
        themeComboBox.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.equals("light")) {
                setting.setTheme("light");
            } else if (newValue.equals("dark")) {
                setting.setTheme("dark");
            }
            accountListDataSource.writeData(accountList);
            loginSession.setLoginSession(account);
            loadPersonalSetting();
        });

        fontStyleComboBox.getItems().addAll("prompt", "sarabun");
        fontStyleComboBox.setValue(setting.getFontStyle());
        fontStyleComboBox.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.equals("prompt")) {
                setting.setFontStyle("prompt");
            } else if (newValue.equals("sarabun")) {
                setting.setFontStyle("sarabun");
            }
            accountListDataSource.writeData(accountList);
            loginSession.setLoginSession(account);
            loadPersonalSetting();
        });

        ToggleGroup sizeGroup = new ToggleGroup();
        smallFontRadioBtn.setToggleGroup(sizeGroup);
        mediumFontRadioBtn.setToggleGroup(sizeGroup);
        largeFontRadioBtn.setToggleGroup(sizeGroup);


        switch (setting.getFontSize()) {
            case "small" -> smallFontRadioBtn.setSelected(true);
            case "medium" -> mediumFontRadioBtn.setSelected(true);
            case "large" -> largeFontRadioBtn.setSelected(true);
        }

        sizeGroup.selectedToggleProperty().addListener(e -> {
                RadioButton radioButton = (RadioButton) sizeGroup.getSelectedToggle();
                if (radioButton == smallFontRadioBtn) {
                    setting.setFontSize("small");
                } else if (radioButton == mediumFontRadioBtn) {
                    setting.setFontSize("medium");
                } else if (radioButton == largeFontRadioBtn) {
                    setting.setFontSize("large");
                }
                accountListDataSource.writeData(accountList);
                loginSession.setLoginSession(account);
                loadPersonalSetting();
        });

    }

    private void loadPersonalSetting() {
        Setting setting = account.getSetting();

        rootPane.getStylesheets().removeIf(s -> s.contains("theme/"));
        rootPane.getStylesheets().add(getClass().getResource("/css/theme/"+ setting.getTheme() +".css").toExternalForm());

        rootPane.getStylesheets().removeIf(s -> s.contains("fontSize/"));
        rootPane.getStylesheets().add(getClass().getResource("/css/fontSize/"+ setting.getFontSize() +".css").toExternalForm());

        rootPane.getStylesheets().removeIf(s -> s.contains("fontStyle/"));
        rootPane.getStylesheets().add(getClass().getResource("/css/fontStyle/"+ setting.getFontStyle() +".css").toExternalForm());
    }

    private void displayProfileImage() {
        profileImage.setFitHeight(120);
        profileImage.setFitWidth(120);
        profileImage.setPreserveRatio(false);
        Circle circle = new Circle(60, 60, 60);
        profileImage.setClip(circle);
        profileImage.setImage(account.getProfileImage());
    }

    @FXML protected void onChangePw() {
        notChangePwPane.setVisible(false);
        notChangePwPane.setManaged(false);

        changePwPane.setVisible(true);
        changePwPane.setManaged(true);


    }

    @FXML protected void onChangePwCancel() {
        notChangePwPane.setVisible(true);
        notChangePwPane.setManaged(true);

        changePwPane.setVisible(false);
        changePwPane.setManaged(false);

        changePwErrorLabel.setText("");
        currentPwField.setText("");
        newPwField.setText("");
        confirmNewPwField.setText("");
    }

    @FXML protected void onChangePwConfirm() {
        if (!account.getAuthentication().checkPassword(currentPwField.getText())) {
            changePwErrorLabel.setText("Wrong password!");
            return;
        } else if (newPwField.getText().isEmpty() ||  confirmNewPwField.getText().isEmpty()) {
            changePwErrorLabel.setText("Please fill all the fields!");
            return;
        } else if (newPwField.getText().length() > 64) {
            changePwErrorLabel.setText("New password can be up to 64 characters.");
            return;
        } else if (newPwField.getText().length() < 8) {
            changePwErrorLabel.setText("New password must be at least 8 characters.");
            return;
        } else if (!newPwField.getText().equals(confirmNewPwField.getText())) {
            changePwErrorLabel.setText("Passwords don't match!");
            return;
        }

        if (account.getAuthentication().checkPassword(currentPwField.getText())) {
            account.getAuthentication().changePassword(newPwField.getText());
            accountListDataSource.writeData(accountList);

            notChangePwPane.setVisible(true);
            notChangePwPane.setManaged(true);

            changePwPane.setVisible(false);
            changePwPane.setManaged(false);

            changePwErrorLabel.setText("");
            currentPwField.setText("");
            newPwField.setText("");
            confirmNewPwField.setText("");

            loginSession.setLoginSession(account);
        }
    }


    @FXML protected void onRemoveProfile() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Remove");
        confirm.setContentText("This will replace your current image with the default image.");
        confirm.setHeaderText("Are you sure?");
        var  userSelection = confirm.showAndWait();
        if (userSelection.isPresent() && userSelection.get() == ButtonType.OK) {
            String oldPath = loginSession.getCurrentAccount().getProfilePicturePath();
            if (!oldPath.equals("/images/defaultPfp.jpg")) {
                File oldFile = new File(oldPath);
                if (oldFile.exists()) {
                    oldFile.delete();
                }
            }
            loginSession.getCurrentAccount().changeProfilePicture("/images/defaultPfp.jpg");
            account.changeProfilePicture("/images/defaultPfp.jpg");
            accountListDataSource.writeData(accountList);
            profileImage.setImage(new Image(getClass().getResource("/images/defaultPfp.jpg").toExternalForm()));
        }
    }

    @FXML protected void onChangeProfile(ActionEvent event) {
        FileChooser chooser = new FileChooser();
        chooser.setInitialDirectory(new File(System.getProperty("user.dir")));
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("images PNG JPG", "*.png", "*.jpg", "*.jpeg"));
        Node source = (Node) event.getSource();
        File file = chooser.showOpenDialog(source.getScene().getWindow());
        if (file != null){
            try {
                File destDir = new File("data","profile");
                if (!destDir.exists()) destDir.mkdirs();
                String[] fileSplit = file.getName().split("\\.");
                String filename = LocalDate.now() + "_"+System.currentTimeMillis() + "."
                        + fileSplit[fileSplit.length - 1];
                Path target = FileSystems.getDefault().getPath(
                        destDir.getAbsolutePath()+System.getProperty("file.separator")+filename
                );
                String oldPath = account.getProfilePicturePath();
                if(!oldPath.equals("/images/defaultPfp.jpg")){
                    File oldFile = new File(oldPath.replace("\\","/"));
                    if(oldFile.exists()){
                        oldFile.delete();
                    }
                }
                Files.copy(file.toPath(), target, StandardCopyOption.REPLACE_EXISTING );
                profileImage.setImage(new Image(target.toUri().toString()));
                loginSession.getCurrentAccount().changeProfilePicture("data/profile/"+filename);
                account.changeProfilePicture("data/profile/" + filename);
                accountListDataSource.writeData(accountList);
                loginSession.setLoginSession(account);
            } catch (IOException e) {
                e.printStackTrace();
            }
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
