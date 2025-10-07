package ku.cs.controllers;

import jakarta.json.Json;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.json.bind.JsonbConfig;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.*;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;

public class LoginController {
    @FXML private TextField usernameTextField;
    @FXML private TextField passwordTextField;
    @FXML private PasswordField passwordPwField;
    @FXML private ToggleButton passwordToggle;
    @FXML private Label usernameError;
    @FXML private Label passwordError;
    @FXML private Label error;

    private Datasource<AccountList> datasourceAccount;
    private AccountList accountList;
    private Datasource<LockerZoneList> datasourceLockerZone;
    private LockerZoneList lockerZoneList;
    private Datasource<RequestList> datasourceRequest;
    private RequestList requestList;
    private LoginSession loginSession;

    @FXML
    public void initialize() {
        loginSession = LoginSession.getLoginSession();
        datasourceLockerZone = new LockerZoneListFileDatasource("lockerZone-list.json");
        lockerZoneList = datasourceLockerZone.readData();
        datasourceRequest = new RequestListFileDatasource("request-list.json");
        requestList = datasourceRequest.readData();
        datasourceAccount = new AccountListDataSource("account-list.json");
        accountList = datasourceAccount.readData();
        expireRequest();
        expireLockersAndReset();
        passwordTextField.textProperty().bindBidirectional(passwordPwField.textProperty());
        passwordTextField.setVisible(false);
        passwordTextField.setManaged(false);
        passwordToggle.selectedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                passwordTextField.setVisible(true);
                passwordTextField.setManaged(true);

                passwordPwField.setVisible(false);
                passwordPwField.setManaged(false);

                String imagePath = getClass().getResource("/images/eye-off-line.png").toExternalForm();
                passwordToggle.setStyle("-fx-graphic: url('"+ imagePath +"');");
            } else {
                passwordPwField.setVisible(true);
                passwordPwField.setManaged(true);

                passwordTextField.setVisible(false);
                passwordTextField.setManaged(false);

                String imagePath = getClass().getResource("/images/eye-line.png").toExternalForm();
                passwordToggle.setStyle("-fx-graphic: url('"+ imagePath +"');");
            }
        });



        usernameError.setText("");
        passwordError.setText("");
        error.setText("");
    }
    private void expireLockersAndReset() {
        boolean check=false;
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        for(LockerZone zone : lockerZoneList.getZoneList()){
            for(Locker locker : zone.getLockerList()) {
                if (locker.getEndDate()!=null   && !locker.getEndDate().isEmpty()) {
                    if (now.isAfter(LocalDateTime.parse(locker.getEndDate(), formatter))) {
                        writeLockerHistory(zone, locker);
                        resetLockerToDefault(zone, locker);
                        check = true;
                    }
                }
            }
        }
        if(check){
            datasourceLockerZone.writeData(lockerZoneList);
        }
    }

    private void writeLockerHistory(LockerZone zone, Locker locker){
        String fileName = "LockerHistory/zone_"+zone.getZoneName()+"/locker_" + locker.getId() + ".json";
        JsonbConfig config = new JsonbConfig().withFormatting(true);
        try{
            File file = new File("data",fileName);
            Files.createDirectories(file.getParentFile().toPath());
            ArrayList<Locker> history = new ArrayList<>();
            if(file.exists()) {
                try (FileInputStream fileInputStream = new FileInputStream(file);
                     InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
                     BufferedReader buffer = new BufferedReader(inputStreamReader)) {
                    Jsonb jsonbRead = JsonbBuilder.create();

                    Locker[] lockerData = jsonbRead.fromJson(buffer, Locker[].class);
                    if(lockerData!=null){
                        history = new ArrayList<>(Arrays.asList(lockerData));
                    }
                } catch(Exception e){
                    history = new ArrayList<>();
                }
            }
            history.add(locker);
            try (FileOutputStream fileOutputStream = new FileOutputStream(file);
                 OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);
                 BufferedWriter buffer = new BufferedWriter(outputStreamWriter)) {

                Jsonb jsonb = JsonbBuilder.create(config);
                jsonb.toJson(history, buffer);

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    private void resetLockerToDefault(LockerZone zone, Locker locker){
        if(locker instanceof ManualLocker manualLocker){
            String password = manualLocker.getPassKey();
            String typeKey =  manualLocker.getTypeKey();
            for(Key key : zone.getKeyList()){
                if(key.getTYPEKEY().equals(typeKey) && key.getPassKey().equals(password)){
                    key.setLockerId(0);
                    key.setAvailable(true);
                }
            }
        }
        locker.setStatus(0);
        locker.setRequester("");
        locker.setInRequest(false);
        locker.setStartDate("");
        locker.setEndDate("");
        locker.changeItemsPicturePath("/images/defaultImageLocker.png");
    }
    private void expireRequest(){
        boolean check=false;
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        for(Request request : requestList.getRequestList()){
            if(request.isExpired())continue;
            String endDate = request.getEndDate();
            LocalDateTime endDateTime = LocalDateTime.parse(endDate, formatter);
            if(now.isAfter(endDateTime)){
                request.setExpired(true);
                check=true;
            }
        }
        if(check) {
            datasourceRequest.writeData(requestList);
        }
    }
    @FXML
    protected void onLogin() {
        String username = usernameTextField.getText();
        String password = passwordTextField.getText();
        error.setText("");
        error.setText("");
        error.setText("");

        if (username.equals("") || accountList.findAccountByUsername(username) == null) {
            usernameError.setText("Invalid username. Please check and try again.");
            return;
        } else {
            usernameError.setText("");
        }

        if (password.equals("") || !accountList.findAccountByUsername(username).getAuthentication().checkPassword(password)) {
            passwordError.setText("Incorrect password. Please try again.");
            return;
        } else {
            passwordError.setText("");
        }

        if (accountList.loginValidate(username,  password)) {
            Account account = accountList.findAccountByUsername(username);
            loginSession.setLoginSession(account);
            String role = accountList.findAccountByUsername(username).getRole();
            datasourceAccount.writeData(accountList);


            if (role.equals("admin")) {
                try {
                    FXRouter.goTo("main-admin-manage-accounts");
                } catch (IOException e) {
                    throw new RuntimeException();
                }
            } else if (role.equals("staff")) {
                Staff staff = (Staff) account;
                try {
                    if (!staff.getAuthentication().getIsDefaultPassword()){
                        FXRouter.goTo("main-staff-manage-locker");
                    }
                    else{
                        FXRouter.goTo("login-staff");
                    }
                } catch (IOException e) {
                    throw new RuntimeException();
                }
            } else if (role.equals("user")) {
                try {
                    FXRouter.goTo("main-user-zone");
                } catch (IOException e) {
                    System.out.println(e);
                }
            }
        } else {
                error.setText("This account is currently disabled.");
            }
    }

    @FXML protected void registerButton() {
        try {
            FXRouter.goTo("register");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }

    @FXML protected void onCreditButton() {
        try {
            FXRouter.goTo("credit");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }

}

