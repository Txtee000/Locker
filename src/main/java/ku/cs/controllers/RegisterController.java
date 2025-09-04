package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import ku.cs.models.AuthenticationList;
import ku.cs.models.UserList;
import ku.cs.services.AuthenticationListFileDatasource;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.UserListFileDatasource;


import java.io.IOException;
import java.util.regex.Pattern;


public class RegisterController {
    @FXML private Label errorUsernameLabel;
    @FXML private Label errorFirstNameLabel;
    @FXML private Label errorLastNameLabel;
    @FXML private Label errorPasswordLabel;
    @FXML private Label errorPasswordConfirmLabel;
    @FXML private Label errorEmailLabel;
    @FXML private Label errorPhoneLabel;
    @FXML private TextField usernameTextField;
    @FXML private TextField passwordTextField;
    @FXML private TextField passwordConfirmTextField;
    @FXML private TextField firstNameTextField;
    @FXML private TextField lastNameTextField;
    @FXML private TextField emailTextField;
    @FXML private TextField phoneNumberTextField;
    private boolean checkInputError;
    private UserList userList;
    private AuthenticationList authentications;
    private Datasource<UserList> datasourceUser;
    private Datasource<AuthenticationList> datasourceAuth;

    @FXML
    public void initialize() {
        datasourceUser = new UserListFileDatasource("data/accounts","user-list.json");
        userList = datasourceUser.readData();
        datasourceAuth = new AuthenticationListFileDatasource("authentications.json");
        authentications = datasourceAuth.readData();
    }
    @FXML
    public void RegisterButton(){
        String usernameString = usernameTextField.getText();
        String passwordString = passwordTextField.getText();
        String passwordConfirmString = passwordConfirmTextField.getText();
        String firstNameString = firstNameTextField.getText();
        String lastNameString = lastNameTextField.getText();
        String emailString = emailTextField.getText();
        String phoneNumberString = phoneNumberTextField.getText();
        checkInputError = checkInputTextField(usernameString,passwordString,passwordConfirmString,
                                              firstNameString,lastNameString,emailString,
                                              phoneNumberString);
        if(checkInputError){
            userList.addUser(usernameString,firstNameString,lastNameString,emailString,phoneNumberString);
            datasourceUser.writeData(userList);
            authentications.addAuthentication(usernameString,passwordString,"user");
            datasourceAuth.writeData(authentications);
            try{
                FXRouter.goTo("login");
            }catch(IOException e){
                throw new RuntimeException(e);
            }
        }
    }
    public boolean checkInputTextField(String usernameString,String passwordString ,String passwordConfirmString,
                                       String firstNameString,String lastNameString,String emailString,
                                       String phoneNumberString) {
        boolean checkInput = true;

        if(!usernameString.trim().equals("")){
            errorUsernameLabel.setText("");
        }
        if(!passwordString.trim().equals("")){
            errorPasswordLabel.setText("");
        }
        if(!passwordConfirmString.trim().equals("")){
            errorPasswordConfirmLabel.setText("");
        }
        if(!firstNameString.trim().equals("")){
            errorFirstNameLabel.setText("");
        }
        if(!lastNameString.trim().equals("")){
            errorLastNameLabel.setText("");
        }
        if (!emailString.trim().equals("")){
            errorEmailLabel.setText("");
        }
        if (!phoneNumberString.trim().equals("")){
            errorPhoneLabel.setText("");
        }
        if(usernameString.trim().equals("")){
            errorUsernameLabel.setTextFill(Color.web("#FF0000"));
            errorUsernameLabel.setText("ชื่อบัญชีผู้ใช้ไม่ถูกต้อง");
            checkInput = false;
        }
        if(passwordString.trim().equals("")){
            errorPasswordLabel.setTextFill(Color.web("#FF0000"));
            errorPasswordLabel.setText("รหัสผ่านไม่ถูกต้อง");
            checkInput = false;
        }
        if(passwordConfirmString.trim().equals("") || !passwordConfirmString.trim().equals(passwordString)){
            errorPasswordConfirmLabel.setTextFill(Color.web("#FF0000"));
            errorPasswordConfirmLabel.setText("ยืนยันรหัสผ่านไม่ถูกต้อง");
            checkInput = false;
        }
        if(firstNameString.trim().equals("")){
            errorFirstNameLabel.setTextFill(Color.web("#FF0000"));
            errorFirstNameLabel.setText("ชื่อไม่ถูกต้อง");
            checkInput = false;
        }
        if(lastNameString.trim().equals("")){
            errorLastNameLabel.setTextFill(Color.web("#FF0000"));
            errorLastNameLabel.setText("นามสกุลไม่ถูกต้อง");
            checkInput = false;
        }
        if(emailString.trim().equals("")){
            errorEmailLabel.setTextFill(Color.web("#FF0000"));
            errorEmailLabel.setText("อีเมลไม่ถูกต้อง");
            checkInput = false;
        }
        else if(emailString.indexOf("@")==-1){
            errorEmailLabel.setTextFill(Color.web("#FF0000"));
            errorEmailLabel.setText("รูปแบบอีเมลไม่ถูกต้อง");
            checkInput = false;
        }
        if(phoneNumberString.trim().equals("") || phoneNumberString.length()!=10 || !Pattern.compile("^\\d+$").matcher(phoneNumberString).matches()){
            errorPhoneLabel.setTextFill(Color.web("#FF0000"));
            errorPhoneLabel.setText("หมายเลขโทรศัพท์ไม่ถูกต้อง");
            checkInput = false;
        }

        if(authentications.isUsernameUsed(usernameString)){
            errorUsernameLabel.setTextFill(Color.web("#FF0000"));
            errorUsernameLabel.setText("ชื่อบัญชีนี้ถูกใช้ไปแล้ว");
            checkInput = false;
        }
        return checkInput;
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
