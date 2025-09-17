package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.Datasource;
import ku.cs.services.FXComponent;
import ku.cs.services.StaffListFileDatasource;
import ku.cs.services.UserListFileDatasource;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class AccountComponentController implements FXComponent.ComponentController {

    @FXML private ImageView pfp;
    @FXML private Label roleLabel;
    @FXML private Label usernameLabel;
    @FXML private Label nameLabel;
    @FXML private Label lastLogin;
    @FXML private Label statusLabel;

    private HashMap<String, String> accountDetails;

    @Override
    public void receiveData(Object data) {
        accountDetails = (HashMap<String, String>) data;
        displayAccount();
        displayPfp();
    }

    private void displayAccount() {

        if (accountDetails != null) {
            switch (accountDetails.get("role")) {
                case "admin":
                    roleLabel.setText("ผู้ดูแลระบบ");
                    break;
                case "user":
                    roleLabel.setText("ผู้ใช้งาน");
                    break;
                case "staff":
                    roleLabel.setText("เจ้าหน้าที่");
                    break;
            }
            statusLabel.setText(accountDetails.get("status"));
            usernameLabel.setText(accountDetails.get("username"));
            lastLogin.setText(accountDetails.get("lastLoginDate") + " " + accountDetails.get("lastLoginTime"));
            nameLabel.setText(accountDetails.get("firstName") + " " + accountDetails.get("lastName"));

        }
    }

    private void displayPfp() {
        Circle circle = new Circle(33, 33, 33);
        pfp.setPreserveRatio(true);
        pfp.setClip(circle);
        if (!accountDetails.get("profilePicturePath").equals("")) {
            pfp.setImage(new Image(accountDetails.get("profilePicturePath")));
        }

    }

    @FXML
    protected void onBan() {
        if (accountDetails.get("status").equals("ปกติ")) {
            Datasource<UserList> userDatasource =  new UserListFileDatasource("data/accounts","user-list.json");
            Datasource<StaffList> staffDatasource =  new StaffListFileDatasource("staff-list.json");
            UserList userList = userDatasource.readData();
            StaffList staffList = staffDatasource.readData();

            if (staffList.findStaffListByUsername(accountDetails.get("username")) != null) {
                Staff staff =  staffList.findStaffListByUsername(accountDetails.get("username"));
                staff.setAccountStatus(false);
                staffDatasource.writeData(staffList);
            } else if (userList.findUserListByUsername(accountDetails.get("username")) != null) {
                User user =  userList.findUserListByUsername(accountDetails.get("username"));
                user.setAccountStatus(false);
                userDatasource.writeData(userList);
            }
            
            accountDetails.put("status", "ถูกระงับ");
            statusLabel.setText("ถูกระงับ");
        }
    }

    @FXML
    protected void onUnban() {
        if (accountDetails.get("status").equals("ถูกระงับ")) {
            Datasource<StaffList> staffDatasource = new StaffListFileDatasource("staff-list.json");
            Datasource<UserList> userDatasource =  new UserListFileDatasource("data/accounts","user-list.json");

            StaffList staffList = staffDatasource.readData();
            UserList userList = userDatasource.readData();

            if (staffList.findStaffListByUsername(accountDetails.get("username")) != null) {
                Staff staff =  staffList.findStaffListByUsername(accountDetails.get("username"));
                staff.setAccountStatus(true);
                staffDatasource.writeData(staffList);
            } else if (userList.findUserListByUsername(accountDetails.get("username")) != null) {
                User user =  userList.findUserListByUsername(accountDetails.get("username"));
                user.setAccountStatus(true);
                userDatasource.writeData(userList);
            }

            accountDetails.put("status", "ปกติ");
            statusLabel.setText("ปกติ");
        }
    }


}
