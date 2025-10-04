package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import ku.cs.models.AccountList;
import ku.cs.models.User;
import ku.cs.services.AccountListDataSource;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.regex.Pattern;


public class RegisterController {
    @FXML private Label errorUsernameLabel;
    @FXML private Label errorFirstNameLabel;
    @FXML private Label errorLastNameLabel;
    @FXML private Label errorPasswordLabel;
    @FXML private Label errorPasswordConfirmLabel;
    @FXML private Label errorEmailLabel;
    @FXML private Label errorPhoneLabel;
    @FXML private Label hashPasswo;
    @FXML private TextField usernameTextField;
    @FXML private PasswordField passwordPasswordField;
    @FXML private PasswordField passwordConfirmPasswordField;
    @FXML private TextField firstNameTextField;
    @FXML private TextField lastNameTextField;
    @FXML private TextField teas;
    @FXML private TextField emailTextField;
    @FXML private TextField phoneNumberTextField;
    private boolean checkInputError;
    private Datasource<AccountList> datasourceAccount;
    private AccountList accountList;

    @FXML
    public void initialize() {
        datasourceAccount = new AccountListDataSource("account-list.json");
        clearErrorLabel();
        accountList = datasourceAccount.readData();
    }
    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encodedhash = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            String hashedPassword = Base64.getEncoder().encodeToString(encodedhash);
            password = hashedPassword;
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return  password;
    }
    @FXML
    private void testHash(){
        System.out.println(hashPassword(teas.getText()));
        hashPasswo.setText(hashPassword(teas.getText()));
    }
    @FXML
    public void RegisterButton(){
        String usernameString = usernameTextField.getText();
        String passwordString = passwordPasswordField.getText();
        String passwordConfirmString = passwordConfirmPasswordField.getText();
        String firstNameString = firstNameTextField.getText();
        String lastNameString = lastNameTextField.getText();
        String emailString = emailTextField.getText();
        String phoneNumberString = phoneNumberTextField.getText();
        checkInputError = checkInputTextField(usernameString,passwordString,passwordConfirmString,
                                              firstNameString,lastNameString,emailString,
                                              phoneNumberString);
        if(checkInputError){
            accountList.addAccount(new User(usernameString,passwordString,firstNameString,lastNameString,emailString,phoneNumberString));
            datasourceAccount.writeData(accountList);

            try{
                FXRouter.goTo("login");
            }catch(IOException e){
                throw new RuntimeException(e);
            }
        }
    }
    private boolean checkEmailFormat(String emailString){
        if(emailString.isEmpty()){
            errorEmailLabel.setText("Please enter a valid email address");
            return false;
        }
        if(!Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}$").matcher(emailString).matches()){
            errorEmailLabel.setText("Invalid Email");
            return false;
        }
        return true;
    }
    private boolean checkPhoneFormat(String phoneNumberString){
        if(phoneNumberString.isEmpty()){
            errorPhoneLabel.setText("Please enter a valid phone number");
            return false;
        }
        if(!Pattern.compile("^0[0-9]{9}$").matcher(phoneNumberString).matches()){
            errorPhoneLabel.setText("Invalid Phone");
            return false;
        }
        return true;
    }
    private boolean checkPasswordFormat(String passwordString){
        if(passwordString.isEmpty()){
            errorPasswordLabel.setText("Please enter a valid password");
            return false;
        }
        if(!(passwordString.length() >= 8 && passwordString.length() <= 25)){
            errorPasswordLabel.setText("Invalid Password");
            return false;
        }
        return true;
    }
    private boolean checkUsernameFormat(String usernameString){
        if(usernameString.isEmpty()){
            errorUsernameLabel.setText("Please enter a valid username");
        }
        if(accountList.findAccountByUsername(usernameString) != null){
            errorUsernameLabel.setText("Username already exists");
            return false;
        }
        return true;
    }
    private boolean checkPasswordConfirmFormat(String passwordConfirmString,String passwordString){
        if(passwordConfirmString.isEmpty()){
            errorPasswordConfirmLabel.setText("Please enter a valid password");
        }
        if(!passwordConfirmString.equals(passwordString)){
            errorPasswordConfirmLabel.setText("Passwords do not match");
            return false;
        }
        return true;
    }
    private boolean checkFirstNameFormat(String firstNameString){
        if(firstNameString.isEmpty()){
            errorFirstNameLabel.setText("Please enter a valid first name");
            return false;
        }
        if(Pattern.compile("[0-9]").matcher(firstNameString).find()){
            errorFirstNameLabel.setText("Invalid firstname");
            return false;
        }
        return true;
    }
    private boolean checkLastNameFormat(String lastNameString){
        if(lastNameString.isEmpty()){
            errorLastNameLabel.setText("Please enter a valid last name");
            return false;
        }
        if(Pattern.compile("[0-9]").matcher(lastNameString).find()){
            errorLastNameLabel.setText("Invalid lastname");
            return false;
        }
        return true;
    }
    public boolean checkInputTextField(String usernameString,String passwordString ,String passwordConfirmString,
                                       String firstNameString,String lastNameString,String emailString,
                                       String phoneNumberString) {
        clearErrorLabel();
       boolean checkFormat = true;
       if(!checkUsernameFormat(usernameString)){
           checkFormat = false;
       }
       if(!checkPasswordFormat(passwordString)){
           checkFormat = false;
       }
       if(!checkPasswordConfirmFormat(passwordConfirmString,passwordString)){
           checkFormat = false;
       }
       if(!checkFirstNameFormat(firstNameString)){
           checkFormat = false;
       }
       if(!checkLastNameFormat(lastNameString)){
           checkFormat = false;
       }
       if(!checkEmailFormat(emailString)){
           checkFormat = false;
       }
       if(!checkPhoneFormat(phoneNumberString)){
           checkFormat = false;
       }
       return checkFormat;
    }
    private void clearErrorLabel(){
        errorUsernameLabel.setText("");
        errorPasswordLabel.setText("");
        errorPasswordConfirmLabel.setText("");
        errorFirstNameLabel.setText("");
        errorLastNameLabel.setText("");
        errorPhoneLabel.setText("");
        errorEmailLabel.setText("");
    }

    @FXML
    protected  void CancelButton(){
        try{
            FXRouter.goTo("login");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }
}
