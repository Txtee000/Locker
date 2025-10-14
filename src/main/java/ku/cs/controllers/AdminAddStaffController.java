package ku.cs.controllers;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class AdminAddStaffController {
    @FXML Label usernameError;
    @FXML Label firstnameError;
    @FXML Label lastnameError;
    @FXML Label pwError;
    @FXML Label confirmPwError;

    @FXML TextField usernameTextField;
    @FXML TextField firstnameTextField;
    @FXML TextField lastnameTextField;
    @FXML TextField passwordTextField;
    @FXML TextField confirmPwTextField;

    @FXML ScrollPane zoneScrollPane;

    @FXML Circle profileCircle;

    @FXML StackPane rootPane;

    private Datasource<AccountList> datasourceAccount;
    private Datasource<LockerZoneList> datasourceLockerZoneList;
    private LockerZoneList lockerZoneList;
    private AccountList accountList;
    private ArrayList<String> staffZones;
    private Account account;
    private File pendingProfilePicture;

    private LoginSession loginSession;

    @FXML
    private void initialize() {

        loginSession = loginSession.getLoginSession();
        loadPersonalSetting();


        datasourceAccount = new AccountListDataSource("account-list.json");
        accountList = datasourceAccount.readData();
        datasourceLockerZoneList = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = datasourceLockerZoneList.readData();

        showGrid(lockerZoneList.getZoneList());
        hideErrors();

        profileCircle.setFill(new ImagePattern(new Image(getClass().getResource("/images/defaultPfp.jpg").toExternalForm())));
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


    private void showGrid(ArrayList<LockerZone> zones) {
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(5);
            vBox.setPadding(new Insets(5,5,5,5));
            staffZones = new ArrayList<>();
            HashMap<String, Object> data = new HashMap<>(); // data for component sent multiple object
            data.put("staffZones", staffZones);

            for (LockerZone zone : zones) {
                data.put("zone", zone);
                data.put("enable", false);
                FXComponent.addTo(vBox, "zone-mini-component", data);
            }

            zoneScrollPane.setContent(vBox);
            zoneScrollPane.setFitToWidth(true);
            zoneScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            zoneScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void hideErrors() {
        usernameError.setText("");
        firstnameError.setText("");
        lastnameError.setText("");
        pwError.setText("");
        confirmPwError.setText("");
    }

    private boolean inputValidation() {
        boolean valid = true;
        if (usernameTextField.getText().trim().isEmpty()) {
            usernameError.setText("Please enter username.");
            valid = false;
        } else if (accountList.findAccountByUsername(usernameTextField.getText().trim()) != null  ) {
            usernameError.setText("Username already exists.");
            valid = false;
        } else if (usernameTextField.getText().trim().length() < 4) {
            usernameError.setText("Username must be at least 4 characters.");
            valid = false;
        } else if (usernameTextField.getText().trim().length() > 20) {
            usernameError.setText("Username must be 20 characters or fewer.");
            valid = false;
        }

        if (firstnameTextField.getText().trim().isEmpty()) {
            firstnameError.setText("Please enter firstname.");
            valid = false;
        } else if (accountList.findAccountByFirstname(firstnameTextField.getText().trim()) != null  ) {
            firstnameError.setText("Firstname already exists.");
            valid = false;
        } else if (firstnameTextField.getText().trim().length() > 30) {
            firstnameError.setText("First name must be 30 characters or fewer.");
            valid = false;
        }

        if (lastnameTextField.getText().trim().isEmpty()) {
            lastnameError.setText("Please enter lastname.");
            valid = false;
        } else if (accountList.findAccountByLastname(lastnameTextField.getText().trim()) != null  ) {
            lastnameError.setText("Lastname already exists.");
            valid = false;
        } else if (lastnameTextField.getText().trim().length() > 30) {
            lastnameError.setText("Last name must be 30 characters or fewer.");
            valid = false;
        }

        if (passwordTextField.getText().isEmpty() || passwordTextField.getText().isBlank()) {
            pwError.setText("Please enter password.");
            valid = false;
        } else if (passwordTextField.getText().length() < 8) {
            pwError.setText("Password must be at least 8 characters.");
            valid = false;
        } else if (passwordTextField.getText().length() > 64) {
            pwError.setText("Password can be up to 64 characters.");
            valid = false;
        }

        if (confirmPwTextField.getText().isEmpty() || confirmPwTextField.getText().isBlank()) {
            confirmPwError.setText("Please confirm password.");
            valid = false;
        } else if (!passwordTextField.getText().equals(confirmPwTextField.getText())) {
            confirmPwError.setText("Password not match.");
            valid = false;
        }


        return valid;
    }


    @FXML protected void onCancel() {
        try{
            FXRouter.goTo("main-admin-manage-staff");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onChangeProfile(ActionEvent event){
        try{
            FileChooser chooser = new FileChooser();
            chooser.setInitialDirectory(new File(System.getProperty("user.dir")));
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("images PNG JPG", "*.png", "*.jpg", "*.jpeg"));
            Node source = (Node) event.getSource();
            File file = chooser.showOpenDialog(source.getScene().getWindow());
            if(file != null){
                pendingProfilePicture = file;
                profileCircle.setFill(new ImagePattern(new Image(file.toURI().toString())));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @FXML protected void onRemoveProfile() {
        pendingProfilePicture = null;
        profileCircle.setFill(new ImagePattern(new Image(getClass().getResource("/images/defaultPfp.jpg").toExternalForm())));
    }

    @FXML protected void onConfirmCreateStaff() {

        hideErrors();
        if (!inputValidation()) {return;} // if input wrong will return

        Staff staff = new Staff(usernameTextField.getText().trim(),
                passwordTextField.getText().trim(),
                firstnameTextField.getText().trim(),
                lastnameTextField.getText().trim()
        );

        staff.addZone(staffZones);
        if(pendingProfilePicture != null){
            try{
                File destDir = new File("data","profile");
                if (!destDir.exists()) destDir.mkdirs();
                String[] fileSplit = pendingProfilePicture.getName().split("\\.");
                String filename = LocalDate.now() + "_" + System.currentTimeMillis() + "."+ fileSplit[fileSplit.length-1];
                Path target = FileSystems.getDefault().getPath(
                        destDir.getAbsolutePath() + System.getProperty("file.separator") + filename
                );
                Files.copy(pendingProfilePicture.toPath(),target,StandardCopyOption.REPLACE_EXISTING);
                staff.changeProfilePicture("data/profile/"+filename);
            }catch (IOException e){
                e.printStackTrace();
            }
        }
        accountList.addAccount(staff);
        datasourceAccount.writeData(accountList);

        try {
            FXRouter.goTo("main-admin-manage-staff");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
