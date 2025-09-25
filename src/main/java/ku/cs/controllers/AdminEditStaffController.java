package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class AdminEditStaffController {
    @FXML Label usernameError;
    @FXML Label firstnameError;
    @FXML Label lastnameError;
    @FXML Label pwError;

    @FXML TextField usernameTextField;
    @FXML TextField firstnameTextField;
    @FXML TextField lastnameTextField;
    @FXML TextField passwordTextField;


    @FXML ScrollPane zoneScrollPane;

    Datasource<AccountList> datasourceAccount;
    AccountList accountList;
    Datasource<LockerZoneList> datasourceLockerZoneList;
    LockerZoneList lockerZoneList;
    Staff staff;
    ArrayList<String> staffZones;


    @FXML
    private void initialize() {
        staff = (Staff) FXRouter.getData();
        hideErrors();
        datasourceAccount = new AccountListDataSource("account-list.json");
        accountList = datasourceAccount.readData();
        datasourceLockerZoneList = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = datasourceLockerZoneList.readData();

        usernameTextField.setText(staff.getAuthentication().getUsername());
        firstnameTextField.setText(staff.getFirstname());
        lastnameTextField.setText(staff.getLastname());
        passwordTextField.setText(staff.getAuthentication().getPassword());


        showGrid(lockerZoneList.getZoneList());
    }

    private void showGrid(ArrayList<LockerZone> zones) {
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(5);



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

        return valid;
    }


    @FXML
    protected void onSave() {
        hideErrors();
        if (!inputValidation()) {return;}
        Staff account = (Staff) accountList.findAccountByUsername(staff.getAuthentication().getUsername());
        account.getAuthentication().changeUsername(usernameTextField.getText());
        account.getAuthentication().changePassword(passwordTextField.getText());
        account.setFirstName(firstnameTextField.getText());
        account.setLastName(lastnameTextField.getText());
        account.replaceZone(staffZones);

        datasourceAccount.writeData(accountList);

        try{
            FXRouter.goTo("main-admin-manage-staff");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

}
