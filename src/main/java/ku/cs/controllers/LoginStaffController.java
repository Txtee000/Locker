package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import ku.cs.models.*;
import ku.cs.services.AccountListDataSource;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;


public class LoginStaffController {
    @FXML private TextField giveCurrentPasswordTextField;
    @FXML private TextField giveNewPasswordTextField;
    @FXML private TextField giveConfirmPasswordTextField;
    @FXML private Label errorLabel;
    @FXML private StackPane rootPane;

    private Datasource<AccountList> datasourceAccount;
    private AccountList accountList;
    private LoginSession loginSession;

    @FXML public void initialize(){
        loginSession = LoginSession.getLoginSession();
        loadPersonalSetting();
        errorLabel.setText("");
        datasourceAccount = new AccountListDataSource("account-list.json");
        accountList = datasourceAccount.readData();

    }
    private void loadPersonalSetting() {
        Setting setting = loginSession.getCurrentAccount().getSetting();

        if (setting != null) {
            rootPane.getStylesheets().removeIf(s -> s.contains("theme/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/theme/"+ setting.getTheme() +".css").toExternalForm());

            rootPane.getStylesheets().removeIf(s -> s.contains("fontSize/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontSize/"+ setting.getFontSize() +".css").toExternalForm());

            rootPane.getStylesheets().removeIf(s -> s.contains("fontStyle/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontStyle/"+ setting.getFontStyle() +".css").toExternalForm());
        }

    }

    @FXML protected void enterChangeNewPassword(){
        String currentPassword = giveCurrentPasswordTextField.getText();
        String newPassword = giveNewPasswordTextField.getText();
        String confirmPassword = giveConfirmPasswordTextField.getText();

        if(currentPassword.equals("") || newPassword.equals("") || confirmPassword.equals("")){
            errorLabel.setText("Enter your password");
            return;
        }
        else if(!newPassword.equals(confirmPassword)){
            errorLabel.setText("New passwords don't match");
            return;
        }
        else if(newPassword.equals(currentPassword)){
            errorLabel.setText("New password must not match the current password.");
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
