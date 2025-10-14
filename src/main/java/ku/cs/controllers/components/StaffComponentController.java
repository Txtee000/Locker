package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.Staff;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;

public class StaffComponentController implements FXComponent.ComponentController{

    @FXML private Label nameLabel;
    @FXML private Label usernameLabel;
    @FXML private Label statusLabel;
    @FXML private Label defaultPwLabel;

    @FXML private Circle profileCircle;

    private Staff staff;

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
            statusLabel.setText("normal");
        } else {
            statusLabel.setText("banned");
        }

        if (staff.getAuthentication().getIsDefaultPassword()) {
            defaultPwLabel.setText(staff.getAuthentication().getPassword());
        }

    }

    private void displayPfp() {
        profileCircle.setFill(new ImagePattern(staff.getProfileImage()));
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
