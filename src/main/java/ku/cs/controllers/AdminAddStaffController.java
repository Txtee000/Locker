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
import javafx.scene.layout.VBox;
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

    @FXML ImageView previewImage;

    Datasource<AccountList> datasourceAccount;
    Datasource<LockerZoneList> datasourceLockerZoneList;
    LockerZoneList lockerZoneList;
    AccountList accountList;
    ArrayList<String> staffZones;
    Account account;
    private File pendingProfilePicture;
    @FXML
    private void initialize() {

        datasourceAccount = new AccountListDataSource("account-list.json");
        accountList = datasourceAccount.readData();
        datasourceLockerZoneList = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = datasourceLockerZoneList.readData();

        showGrid(lockerZoneList.getZoneList());
        hideErrors();

    }


    private void showGrid(ArrayList<LockerZone> zones) {
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(5);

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
        if (usernameTextField.getText().isEmpty()) {
            usernameError.setText("Please enter username");
            valid = false;
        } else if (accountList.findAccountByUsername(usernameTextField.getText()) != null  ) {
            usernameError.setText("username already exists");
            valid = false;
        }
        if (firstnameTextField.getText().isEmpty()) {
            firstnameError.setText("Please enter firstname");
            valid = false;
        }
        if (lastnameTextField.getText().isEmpty()) {
            lastnameError.setText("Please enter lastname");
            valid = false;
        }
        if (passwordTextField.getText().isEmpty()) {
            pwError.setText("Please enter password");
            valid = false;
        }
        if (confirmPwTextField.getText().isEmpty()) {
            confirmPwError.setText("Please confirm password");
            valid = false;
        } else if (!passwordTextField.getText().equals(confirmPwTextField.getText())) {
            confirmPwError.setText("password not match");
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
                previewImage.setImage(new Image(file.toURI().toString()));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @FXML protected void onConfirmCreateStaff() {

        hideErrors();
        System.out.println(staffZones);
        if (!inputValidation()) {return;} // if input wrong will return

        Staff staff = new Staff(usernameTextField.getText(),
                passwordTextField.getText(),
                firstnameTextField.getText(),
                lastnameTextField.getText()
        );

        staff.addZone(staffZones);
        if(pendingProfilePicture != null){
            try{
                File destDir = new File("data/profile/");
                if (!destDir.exists()) destDir.mkdirs();
                String[] fileSplit = pendingProfilePicture.getName().split("\\.");
                String filename = LocalDate.now() + "_" + System.currentTimeMillis() + "."+ fileSplit[fileSplit.length-1];
                Path target = FileSystems.getDefault().getPath(
                        destDir.getAbsolutePath() + System.getProperty("file.separator") + filename
                );
                Files.copy(pendingProfilePicture.toPath(),target,StandardCopyOption.REPLACE_EXISTING);
                staff.changeProfilePicture("data"+File.separator+"profile"+File.separator+filename);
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
