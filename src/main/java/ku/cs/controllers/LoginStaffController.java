package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import ku.cs.models.AccountList;
import ku.cs.models.Authentication;
import ku.cs.models.LoginSession;
import ku.cs.models.Staff;
import ku.cs.services.AccountListDataSource;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;


public class LoginStaffController {
    @FXML private TextField giveCurrentPasswordTextField;
    @FXML private TextField giveNewPasswordTextField;
    @FXML private TextField giveConfirmPasswordTextField;
    @FXML private Label errorLabel;

    private Datasource<AccountList> datasourceAccount;
    private AccountList accountList;
    private String username;
    private LoginSession loginSession;

    @FXML public void initialize(){
        loginSession = LoginSession.getLoginSession();

        errorLabel.setText("");
        datasourceAccount = new AccountListDataSource("account-list.json");
        accountList = datasourceAccount.readData();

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
            accountList.changePassword(loginSession.getCurrentUsername(),currentPassword, newPassword);
            errorLabel.setText("");


            Staff staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
            staff.getAuthentication().setIsDefaultPassword(false);

            datasourceAccount.writeData(accountList);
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
