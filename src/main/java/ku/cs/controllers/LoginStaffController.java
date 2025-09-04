package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import ku.cs.models.Authentication;
import ku.cs.models.AuthenticationList;
import ku.cs.models.Staff;
import ku.cs.models.StaffList;
import ku.cs.services.AuthenticationListFileDatasource;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.StaffListFileDatasource;

public class LoginStaffController {
    @FXML private TextField giveCurrentPasswordTextField;
    @FXML private TextField giveNewPasswordTextField;
    @FXML private TextField giveConfirmPasswordTextField;
    @FXML private Label errorLabel;

    private Datasource<StaffList> datasourceStaff;
    private Datasource<AuthenticationList> datasourceAuthentication;
    private StaffList staffList;
    private AuthenticationList authenticationList;
    private String username;
    @FXML public void initialize(){
        errorLabel.setText("");
        datasourceAuthentication = new AuthenticationListFileDatasource("authentications.json");
        datasourceStaff = new StaffListFileDatasource("staff-list.json");
        staffList = datasourceStaff.readData();
        authenticationList = datasourceAuthentication.readData();


    }

    @FXML protected void enterChangeNewPassword(){
        String currentPassword = giveCurrentPasswordTextField.getText();
        String newPassword = giveNewPasswordTextField.getText();
        String confirmPassword = giveConfirmPasswordTextField.getText();

        if(currentPassword.equals("") || newPassword.equals("") || confirmPassword.equals("")){
            errorLabel.setText("กรุณากรอกรหัสผ่านให้ครบทุกช่อง");
            return;
        }
        else if(!newPassword.equals(confirmPassword)){
            errorLabel.setText("รหัสผ่านใหม่ไม่ตรงกัน");
            return;
        }
        else if(newPassword.equals(currentPassword)){
            errorLabel.setText("รหัสผ่านต้องไม่เหมือนรหัสผ่านปัจจุบัน");
            return;
        }

        try{
            authenticationList.changePassword(Authentication.currentUsername, newPassword);
            errorLabel.setText("");

            staffList.changeFirstTimeLogin(Authentication.currentUsername); // change true -> false
            Staff staff = staffList.findStaffListByUsername(Authentication.currentUsername);

            datasourceAuthentication.writeData(authenticationList);
            datasourceStaff.writeData(staffList);
            FXRouter.goTo("main-staff-manage-locker");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    @FXML protected void onBackButtonClick(){
        try{
            FXRouter.goTo("login");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }




}
