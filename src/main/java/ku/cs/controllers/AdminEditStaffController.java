package ku.cs.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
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
import java.lang.reflect.Field;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class AdminEditStaffController {
    @FXML Label usernameError;
    @FXML Label firstnameError;
    @FXML Label lastnameError;
    @FXML Label pwError;
    @FXML Label pageLabel;

    @FXML TextField usernameTextField;
    @FXML TextField firstnameTextField;
    @FXML TextField lastnameTextField;
    @FXML TextField passwordTextField;

    @FXML Circle profileCircle;
    @FXML ScrollPane zoneScrollPane;
    @FXML StackPane rootPane;

    private File pendingProfilePicture;
    private Datasource<AccountList> datasourceAccount;
    private AccountList accountList;
    private Datasource<LockerZoneList> datasourceLockerZoneList;
    private LockerZoneList lockerZoneList;
    private Staff staff;
    private ArrayList<String> staffZones;
    private Staff account;

    private LoginSession loginSession;

    @FXML
    private void initialize() {
        staff = (Staff) FXRouter.getData();

        loginSession = LoginSession.getLoginSession();
        loadPersonalSetting();
        hideErrors();

        datasourceAccount = new AccountListDataSource("account-list.json");
        accountList = datasourceAccount.readData();

        datasourceLockerZoneList = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = datasourceLockerZoneList.readData();

        account = (Staff) accountList.findAccountByUsername(staff.getAuthentication().getUsername());

        profileCircle.setFill(new ImagePattern(account.getProfileImage()));
        pageLabel.setText("Information of " + account.getFirstname() );
        usernameTextField.setText(staff.getAuthentication().getUsername());
        firstnameTextField.setText(staff.getFirstname());
        lastnameTextField.setText(staff.getLastname());


        showGrid(lockerZoneList.getZoneList());
    }

    private void loadPersonalSetting() {
        Setting setting = loginSession.getCurrentAccount().getSetting();

        rootPane.getStylesheets().removeIf(s -> s.contains("theme/"));
        rootPane.getStylesheets().add(getClass().getResource("/css/theme/"+ setting.getTheme() +".css").toExternalForm());

        rootPane.getStylesheets().removeIf(s -> s.contains("fontSize/"));
        rootPane.getStylesheets().add(getClass().getResource("/css/fontSize/"+ setting.getFontSize() +".css").toExternalForm());

        rootPane.getStylesheets().removeIf(s -> s.contains("fontStyle/"));
        rootPane.getStylesheets().add(getClass().getResource("/css/fontStyle/"+ setting.getFontStyle() +".css").toExternalForm());
    }



    private void showGrid(ArrayList<LockerZone> zones) {
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(5);
            vBox.setPadding(new Insets(5,5,5,5));


            staffZones = staff.getZoneList();
            HashMap<String, Object> data = new HashMap<>(); // data for component sent multiple object
            data.put("staffZones", staffZones);

            for (LockerZone zone : zones) {
                data.put("zone", zone);
                if (staffZones.contains(zone.getZoneName())) {
                    data.put("enable", true);
                } else {
                    data.put("enable", false);
                }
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

    @FXML void onChangeProfile(ActionEvent event){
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

    @FXML void onRemoveProfile() {
        pendingProfilePicture = null;
        account.changeProfilePicture("/images/defaultPfp.jpg");
        profileCircle.setFill(new ImagePattern(new Image(getClass().getResource("/images/defaultPfp.jpg").toExternalForm())));

    }

    private void hideErrors() {
        usernameError.setText("");
        firstnameError.setText("");
        lastnameError.setText("");
        pwError.setText("");
    }
    @FXML protected void onCancel() {
        try{
            FXRouter.goTo("main-admin-manage-staff");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    private boolean inputValidation() {
        boolean valid = true;
        Account account = accountList.findAccountByUsername(usernameTextField.getText());

        if (usernameTextField.getText().isEmpty()) {
            usernameError.setText("Please enter username");
            valid = false;
        } else if (account != null) {
            if (!account.getAuthentication().getUsername().equals(usernameTextField.getText().trim())) {
                usernameError.setText("username already exists");
                valid = false;
            }
            valid = true;

        }
        if (staff.getFirstname().equals(firstnameTextField.getText().trim())) {
            valid = true;
        } else if (firstnameTextField.getText().isEmpty()) {
            firstnameError.setText("Please enter firstname");
            valid = false;
        } else if (accountList.findAccountByFirstname(firstnameTextField.getText().trim()) != null) {
            firstnameError.setText("firstname already exists");
            valid = false;
        }

        if (staff.getLastname().equals(lastnameTextField.getText().trim())) {
            valid = true;
        } else if (lastnameTextField.getText().isEmpty()) {
            lastnameError.setText("Please enter lastname");
            valid = false;
        } else if (accountList.findAccountByLastname(lastnameTextField.getText().trim()) != null) {
            lastnameError.setText("lastname already exists");
            valid = false;
        }

        return valid;
    }


    @FXML
    protected void onSave() {
        hideErrors();
        if (!inputValidation()) {return;}

        account.getAuthentication().changeUsername(usernameTextField.getText().trim());
        if (!passwordTextField.getText().isEmpty()) {
            account.getAuthentication().changePassword(passwordTextField.getText());
            if (account.getAuthentication().getIsDefaultPassword()) {
                account.getAuthentication().setIsDefaultPassword(false);
            }
        }
        account.setFirstName(firstnameTextField.getText().trim());
        account.setLastName(lastnameTextField.getText().trim());
        account.replaceZone(staffZones);

        if(pendingProfilePicture != null){
            try{
                File destDir = new File("data","profile");
                if(!destDir.exists())destDir.mkdirs();
                String[] fileSplit = pendingProfilePicture.getName().split("\\.");
                String filename = LocalDate.now() + "_" + System.currentTimeMillis() + "."+ fileSplit[fileSplit.length-1];
                Path target = FileSystems.getDefault().getPath(
                        destDir.getAbsolutePath() + System.getProperty("file.separator") + filename
                );
                String oldPath = account.getProfilePicturePath();
                Files.copy(pendingProfilePicture.toPath(),target,StandardCopyOption.REPLACE_EXISTING);

                account.changeProfilePicture("data/profile/"+filename);

                if(!oldPath.equals("/images/defaultPfp.jpg")){
                    File oldFile = new File(oldPath);
                    if(oldFile.exists()){
                        oldFile.delete();
                    }
                }

            }catch (IOException e){
                e.printStackTrace();
            }
        }
        datasourceAccount.writeData(accountList);

        try{
            FXRouter.goTo("main-admin-manage-staff");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

}
