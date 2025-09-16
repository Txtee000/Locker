package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import ku.cs.services.FXComponent;

import java.util.HashMap;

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
    }


}
