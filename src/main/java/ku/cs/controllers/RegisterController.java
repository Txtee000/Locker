package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import ku.cs.models.Account;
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
    private boolean isFirstNameTaken(String firstNameString){
        for(Account account :accountList.getAccountList()){
            if(account.getFirstname().equals(firstNameString)){
                return true;
            }
        }
        return false;
    }

    private boolean isLastNameTaken(String lastNameString){
        for(Account account :accountList.getAccountList()){
            if(account.getLastname().equals(lastNameString)){
                return true;
            }
        }
        return false;
    }

    private boolean isEmailTaken(String emailString){
        for(Account account: accountList.getAccountList()){
           if(account instanceof User user){
               if(emailString.equals(user.getEmail())){
                   return true;
               }
           }
        }
        return false;
    }

    private boolean isPhoneNumberTaken(String phoneNumberString){
        for(Account account: accountList.getAccountList()){
            if(account instanceof User user){
                if (user.getPhoneNumber().equals(phoneNumberString)) {
                    return true;
                }
            }
        }
        return false;
    }


    private boolean checkEmailFormat(String emailString){
        if(emailString.isEmpty()){
            errorEmailLabel.setText("Please enter your email address.");
            return false;
        }
        if(!Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}$").matcher(emailString).matches()){
            errorEmailLabel.setText("Enter a valid email address.");
            return false;
        }
        if(isEmailTaken(emailString)){
            errorEmailLabel.setText("This email address is already taken.");
            return false;
        }
        return true;
    }
    private boolean checkPhoneFormat(String phoneNumberString){
        if(phoneNumberString.isEmpty()){
            errorPhoneLabel.setText("Please enter your phone number.");
            return false;
        }
        if(!Pattern.compile("^0[0-9]{9}$").matcher(phoneNumberString).matches()){
            errorPhoneLabel.setText("Enter a valid 10-digit number.");
            return false;
        }
        if(isPhoneNumberTaken(phoneNumberString)){
            errorPhoneLabel.setText("This phone number is already taken.");
            return false;
        }
        return true;
    }
    private boolean checkPasswordFormat(String passwordString){
        if(passwordString.isEmpty()){
            errorPasswordLabel.setText("Please enter a password.");
            return false;
        }

        if(!(passwordString.length() >= 8 && passwordString.length() <= 64)){
            errorPasswordLabel.setText("Password must be 8–64 characters.");
            return false;
        }



        return true;
    }
    private boolean checkUsernameFormat(String usernameString){
        if(usernameString.isEmpty()){
            errorUsernameLabel.setText("Please enter a username.");
            return false;
        }
        if(usernameString.length() < 4 || usernameString.length() > 20){
            errorUsernameLabel.setText("Username must be 4–20 characters.");
            return false;
        }

        if(accountList.findAccountByUsername(usernameString) != null){
            errorUsernameLabel.setText("Username is already taken.");
            return false;
        }
        return true;
    }
    private boolean checkPasswordConfirmFormat(String passwordConfirmString,String passwordString){
        if(passwordConfirmString.isEmpty()){
            errorPasswordConfirmLabel.setText("Please confirm your password.");
        }
        if(!passwordConfirmString.equals(passwordString)){
            errorPasswordConfirmLabel.setText("Passwords do not match.");
            return false;
        }
        return true;
    }
    private boolean checkFirstNameFormat(String firstNameString){
        if(firstNameString.isEmpty()){
            errorFirstNameLabel.setText("Please enter your first name.");
            return false;
        }

        if(firstNameString.length() > 30){
            errorFirstNameLabel.setText("First name must be less than 30 characters.");
        }

        if(Pattern.compile("[0-9]").matcher(firstNameString).find()){
            errorFirstNameLabel.setText("First name cannot contain numbers.");
            return false;
        }
        if(isFirstNameTaken(firstNameString)){
            errorFirstNameLabel.setText("First name is already taken.");
            return false;
        }
        return true;
    }

    private boolean checkLastNameFormat(String lastNameString){
        if(lastNameString.isEmpty()){
            errorLastNameLabel.setText("Please enter your last name.");
            return false;
        }

        if(lastNameString.length() > 30){
            errorLastNameLabel.setText("Last name must be less than 30 characters.");
        }

        if(Pattern.compile("[0-9]").matcher(lastNameString).find()){
            errorLastNameLabel.setText("Last name cannot contain numbers.");
            return false;
        }
        if(isLastNameTaken(lastNameString)){
            errorLastNameLabel.setText("Last name is already taken.");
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
