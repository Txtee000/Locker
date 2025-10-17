package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.StackPane;
import ku.cs.models.*;
import ku.cs.services.AccountListDataSource;
import ku.cs.services.DataSource;
import ku.cs.services.FXRouter;


public class LoginStaffController {
    @FXML private TextField currentPasswordTextField;
    @FXML private TextField newPasswordTextField;
    @FXML private TextField confirmPasswordTextField;
    @FXML private PasswordField currentPasswordPwField;
    @FXML private PasswordField newPasswordPwField;
    @FXML private PasswordField confirmNewPasswordPwField;
    @FXML private ToggleButton currentPasswordToggle;
    @FXML private ToggleButton newPasswordToggle;
    @FXML private ToggleButton confirmPasswordToggle;
    @FXML private Label errorLabel;
    @FXML private StackPane rootPane;

    private DataSource<AccountList> accountListDataSource;
    private AccountList accountList;
    private LoginSession loginSession;

    @FXML public void initialize(){
        loginSession = LoginSession.getLoginSession();
        loadPersonalSetting();
        errorLabel.setText("");
        accountListDataSource = new AccountListDataSource();
        accountList = accountListDataSource.readData();
        setPasswordFields();
    }
    private void loadPersonalSetting() {
        Setting setting = loginSession.getCurrentAccount().getSetting();

        if (setting != null) {
            rootPane.getStylesheets().removeIf(s -> s.contains("theme/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/theme/"+ setting.getTheme() +".css").toExternalForm());

            rootPane.getStylesheets().removeIf(s -> s.contains("fontSize/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontSize/"+ setting.getFontSize() +".css").toExternalForm());

            rootPane.getStylesheets().removeIf(s -> s.contains("fontFamily/"));
            rootPane.getStylesheets().add(getClass().getResource("/css/fontFamily/" + setting.getFontFamily() +".css").toExternalForm());
        }

    }
    private void setPasswordFields() {
        currentPasswordTextField.textProperty().bindBidirectional(currentPasswordPwField.textProperty());
        currentPasswordTextField.setVisible(false);
        currentPasswordTextField.setManaged(false);
        currentPasswordToggle.selectedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                currentPasswordTextField.setVisible(true);
                currentPasswordTextField.setManaged(true);

                currentPasswordPwField.setVisible(false);
                currentPasswordPwField.setManaged(false);

                String imagePath = getClass().getResource("/images/eye-off-line.png").toExternalForm();
                currentPasswordToggle.setStyle("-fx-graphic: url('"+ imagePath +"');");
            } else {
                currentPasswordPwField.setVisible(true);
                currentPasswordPwField.setManaged(true);

                currentPasswordTextField.setVisible(false);
                currentPasswordTextField.setManaged(false);

                String imagePath = getClass().getResource("/images/eye-line.png").toExternalForm();
                currentPasswordToggle.setStyle("-fx-graphic: url('"+ imagePath +"');");
            }
        });


        newPasswordTextField.textProperty().bindBidirectional(newPasswordPwField.textProperty());
        newPasswordTextField.setVisible(false);
        newPasswordTextField.setManaged(false);
        newPasswordToggle.selectedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                newPasswordTextField.setVisible(true);
                newPasswordTextField.setManaged(true);

                newPasswordPwField.setVisible(false);
                newPasswordPwField.setManaged(false);

                String imagePath = getClass().getResource("/images/eye-off-line.png").toExternalForm();
                newPasswordToggle.setStyle("-fx-graphic: url('"+ imagePath +"');");
            } else {
                newPasswordPwField.setVisible(true);
                newPasswordPwField.setManaged(true);

                newPasswordTextField.setVisible(false);
                newPasswordTextField.setManaged(false);

                String imagePath = getClass().getResource("/images/eye-line.png").toExternalForm();
                newPasswordToggle.setStyle("-fx-graphic: url('"+ imagePath +"');");
            }
        });

        confirmPasswordTextField.textProperty().bindBidirectional(confirmNewPasswordPwField.textProperty());
        confirmPasswordTextField.setVisible(false);
        confirmPasswordTextField.setManaged(false);
        confirmPasswordToggle.selectedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                confirmPasswordTextField.setVisible(true);
                confirmPasswordTextField.setManaged(true);

                confirmNewPasswordPwField.setVisible(false);
                confirmNewPasswordPwField.setManaged(false);

                String imagePath = getClass().getResource("/images/eye-off-line.png").toExternalForm();
                confirmPasswordToggle.setStyle("-fx-graphic: url('"+ imagePath +"');");
            } else {
                confirmNewPasswordPwField.setVisible(true);
                confirmNewPasswordPwField.setManaged(true);

                confirmPasswordTextField.setVisible(false);
                confirmPasswordTextField.setManaged(false);

                String imagePath = getClass().getResource("/images/eye-line.png").toExternalForm();
                confirmPasswordToggle.setStyle("-fx-graphic: url('"+ imagePath +"');");
            }
        });
    }

    @FXML protected void enterChangeNewPassword(){
        String currentPassword = currentPasswordTextField.getText();
        String newPassword = newPasswordTextField.getText();
        String confirmPassword = confirmPasswordTextField.getText();

        if(currentPassword.equals("") || newPassword.equals("") || confirmPassword.equals("")){
            errorLabel.setText("Enter your password");
            return;
        }
        else if(!currentPassword.equals(loginSession.getCurrentAccount().getAuthentication().getPassword())){
            errorLabel.setText("Current password wrong");
            return;
        }
        else if(!newPassword.equals(confirmPassword)){
            errorLabel.setText("New password don't match");
            return;
        }
        else if(newPassword.equals(currentPassword)){
            errorLabel.setText("New password must not match the current password.");
            return;
        }
        else if(!(newPassword.length() >= 8 && newPassword.length() <= 64)){
            errorLabel.setText("Password must be 8–64 characters.");
            return;
        }


        try{
            accountList.changePassword(loginSession.getCurrentUsername(),currentPassword, newPassword);
            errorLabel.setText("");


            Staff staff = (Staff) accountList.findAccountByUsername(loginSession.getCurrentUsername());
            staff.getAuthentication().setIsDefaultPassword(false);

            accountListDataSource.writeData(accountList);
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
