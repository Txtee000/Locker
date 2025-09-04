package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.services.FXComponent;

import java.util.HashMap;

public class AccountComponentController implements FXComponent.ComponentController {

    @FXML private Label roleLabel;
    @FXML private Label usernameLabel;
    @FXML private Label nameLabel;
    @FXML private Label lastLoginDateLabel;
    @FXML private Label lastLoginTimeLabel;

    private HashMap<String, String> accountDetails;

    @Override
    public void receiveData(Object data) {
        accountDetails = (HashMap<String, String>) data;
        displayAccount();
    }

    private void displayAccount() {
        if (accountDetails != null) {
            roleLabel.setText(accountDetails.get("role"));
            usernameLabel.setText(accountDetails.get("username"));
            lastLoginDateLabel.setText(accountDetails.get("lastLoginDate"));
            lastLoginTimeLabel.setText(accountDetails.get("lastLoginTime"));
            nameLabel.setText(accountDetails.get("firstName") + " " + accountDetails.get("lastName"));

        }
    }


}
