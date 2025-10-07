package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import ku.cs.models.Staff;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;

public class StaffComponentController implements FXComponent.ComponentController{

    @FXML private Label nameLabel;
    @FXML private Label usernameLabel;
    @FXML private Label statusLabel;
    @FXML private Label defaultPwLabel;

    @FXML private ImageView profileImage;;

    Staff staff;

    @Override
    public void receiveData(Object data) {
        staff = (Staff) data;
        displayStaff();
        displayPfp();
    }

    private void displayStaff() {
        nameLabel.setText(staff.getFirstname()+ " "+staff.getLastname());
        usernameLabel.setText(staff.getAuthentication().getUsername());
        if (staff.getAccountStatus()) {
            statusLabel.setText("ปกติ");
        } else {
            statusLabel.setText("ถูกระงับ");
        }

        if (staff.getAuthentication().getIsDefaultPassword()) {
            defaultPwLabel.setText(staff.getAuthentication().getPassword());
        }

    }

    private void displayPfp() {
        Circle circle = new Circle(25, 25, 25);
        profileImage.setFitWidth(50);
        profileImage.setFitHeight(50);
        profileImage.setPreserveRatio(false);
        profileImage.setClip(circle);
        if (!staff.getProfilePicturePath().isEmpty()) {
            profileImage.setImage(staff.getProfileImage());
        }

    }

    @FXML
    protected void onEditInfo() {
        try{
            FXRouter.goTo("admin-edit-staff", staff);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
