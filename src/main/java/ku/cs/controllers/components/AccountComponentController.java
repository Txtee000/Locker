package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.AccountListDataSource;
import ku.cs.services.DataSource;
import ku.cs.services.FXComponent;

public class AccountComponentController implements FXComponent.ComponentController {

    @FXML private Circle pfp;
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
                    roleLabel.setText("admin");
                    roleLabel.setStyle("-fx-background-color: #ff5353;");
                    break;
                case "user":
                    roleLabel.setText("user");
                    roleLabel.setStyle("-fx-background-color: #5bbe48;");
                    break;
                case "staff":
                    roleLabel.setText("staff");
                    roleLabel.setStyle("-fx-background-color: #538fff;");
                    break;
            }

            if (accountDetails.getAccountStatus()) {
                statusLabel.setText("normal");
                unBanButton.setDisable(true);
            } else {
                statusLabel.setText("banned");
                banButton.setDisable(true);
            }
            usernameLabel.setText(accountDetails.getAuthentication().getUsername());
            String lastLoginDateTime = accountDetails.getAuthentication().getLastLoginDateTime();
            lastLogin.setText(lastLoginDateTime.replace("T", " "));
            nameLabel.setText(accountDetails.getFirstname() + " " + accountDetails.getLastname());

        }
    }

    private void displayPfp() {
        pfp.setFill(new ImagePattern(accountDetails.getProfileImage()));
    }

    @FXML
    protected void onBan() {
        DataSource<AccountList> dataSourceAccount = new AccountListDataSource();
        AccountList accountList = dataSourceAccount.readData();
        if (accountList.findAccountByUsername(accountDetails.getAuthentication().getUsername()).getAccountStatus()) { // check that account status is true
            Account account = accountList.findAccountByUsername(accountDetails.getAuthentication().getUsername());
            if (account != null) {
                account.setAccountStatus(false);
                dataSourceAccount.writeData(accountList);
            }
            statusLabel.setText("banned");
            banButton.setDisable(true);
            unBanButton.setDisable(false);
        }
    }

    @FXML
    protected void onUnban() {
        DataSource<AccountList> dataSourceAccount = new AccountListDataSource();
        AccountList accountList = dataSourceAccount.readData();
        if (!accountList.findAccountByUsername(accountDetails.getAuthentication().getUsername()).getAccountStatus()) { // check that account status is false
            Account account = accountList.findAccountByUsername(accountDetails.getAuthentication().getUsername());
            if (account != null) {
                account.setAccountStatus(true);
                dataSourceAccount.writeData(accountList);
            }

            statusLabel.setText("normal");
            banButton.setDisable(false);
            unBanButton.setDisable(true);
        }
    }


}
