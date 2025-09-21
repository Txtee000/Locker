package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.AccountListDataSource;
import ku.cs.services.Datasource;
import ku.cs.services.FXComponent;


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

    @FXML private Button unBanButton;
    @FXML private Button banButton;

    private Account accountDetails;

    @Override
    public void receiveData(Object data) {
        accountDetails = (Account) data;

        if (accountDetails.getRole().equals("admin")) {
            unBanButton.setDisable(true);
            banButton.setDisable(true);
        }

        displayAccount();
        displayPfp();
    }

    private void displayAccount() {

        if (accountDetails != null) {
            switch (accountDetails.getRole()) {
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

            if (accountDetails.getAccountStatus()) {
                statusLabel.setText("ปกติ");
                unBanButton.setDisable(true);
            } else {
                statusLabel.setText("ถูกระงับ");
                banButton.setDisable(true);
            }
            usernameLabel.setText(accountDetails.getAuthentication().getUsername());
            lastLogin.setText(accountDetails.getAuthentication().getLastLoginDateTime());
            nameLabel.setText(accountDetails.getFirstname() + " " + accountDetails.getLastname());

        }
    }

    private void displayPfp() {
        Circle circle = new Circle(33, 33, 33);
        pfp.setPreserveRatio(true);
        pfp.setClip(circle);
        if (!accountDetails.getProfilePicturePath().equals("")) {
            pfp.setImage(new Image(accountDetails.getProfilePicturePath()));
        }

    }

    @FXML
    protected void onBan() {
        Datasource<AccountList> datasourceAccount = new AccountListDataSource("account-list.json");
        AccountList accountList = datasourceAccount.readData();
        if (accountList.findAccountByUsername(accountDetails.getAuthentication().getUsername()).getAccountStatus()) { // check that account status is true
            Account account = accountList.findAccountByUsername(accountDetails.getAuthentication().getUsername());
            if (account != null) {
                account.setAccountStatus(false);
                datasourceAccount.writeData(accountList);
            }
            statusLabel.setText("ถูกระงับ");
            banButton.setDisable(true);
            unBanButton.setDisable(false);
        }
    }

    @FXML
    protected void onUnban() {
        Datasource<AccountList> datasourceAccount = new AccountListDataSource("account-list.json");
        AccountList accountList = datasourceAccount.readData();
        if (!accountList.findAccountByUsername(accountDetails.getAuthentication().getUsername()).getAccountStatus()) { // check that account status is false
            Account account = accountList.findAccountByUsername(accountDetails.getAuthentication().getUsername());
            if (account != null) {
                account.setAccountStatus(true);
                datasourceAccount.writeData(accountList);
            }

            statusLabel.setText("ปกติ");
            banButton.setDisable(false);
            unBanButton.setDisable(true);
        }
    }


}
