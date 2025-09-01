package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import ku.cs.models.UserList;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.UserListDatasource;

import java.io.IOException;

public class RegisterController {
    @FXML private Label errorUsernameLabel;
    @FXML private Label errorFirstNameLabel;
    @FXML private Label errorLastNameLabel;
    @FXML private Label errorPasswordLabel;
    @FXML private Label errorPasswordConfirmLabel;
    @FXML private Label errorEmailLabel;
    @FXML private Label errorPhoneLabel;
    @FXML private Label registerLabel;
    @FXML private TextField usernameTextField;
    @FXML private TextField passwordTextField;
    @FXML private TextField passwordConfirmTextField;
    @FXML private TextField firstNameTextField;
    @FXML private TextField lastNameTextField;
    @FXML private TextField emailTextField;
    @FXML private TextField phoneNumberTextField;
    private boolean checkInputError;
    private UserList userList;
    private Datasource<UserList> datasource;

    @FXML
    public void initialize() {
        datasource = new UserListDatasource("data","user-list.csv");
        userList = datasource.readData();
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
            userList.addUser(usernameString,passwordString,firstNameString,lastNameString,emailString,phoneNumberString);
            datasource.writeData(userList);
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
        if(passwordConfirmString.trim().equals("")){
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
        if(phoneNumberString.trim().equals("")){
            errorPhoneLabel.setTextFill(Color.web("#FF0000"));
            errorPhoneLabel.setText("หมายเลขโทรศัพท์ไม่ถูกต้อง");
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
