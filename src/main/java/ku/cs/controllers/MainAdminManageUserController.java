package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class MainAdminManageUserController {
    @FXML private Label usernameLabel;
    @FXML private ScrollPane accountListScrollPane;

    private Datasource<AuthenticationList> authenticationDatasource;
    private AuthenticationList  authenticationList;

    private Datasource<UserList> userDatasource;
    private Datasource<StaffList>  staffDatasource;
    private Datasource<AccountList> adminDatasource;



    @FXML
    public void initialize() {
        usernameLabel.setText(Authentication.currentUsername);
        authenticationDatasource = new AuthenticationListFileDatasource("authentications.json");
        authenticationList = authenticationDatasource.readData();

        userDatasource = new UserListFileDatasource("data/accounts","user-list.json");
        adminDatasource = new AdminListFileDatasource("admin-list.json");
        staffDatasource = new StaffListFileDatasource("staff-list.json");
        UserList users = userDatasource.readData();
        AccountList admins = adminDatasource.readData();
        StaffList staffs = staffDatasource.readData();

        ArrayList<Account> accounts = new ArrayList<>();

        accounts.addAll(users.getUserList());
        accounts.addAll(staffs.getStaffList());
        accounts.addAll(admins.getAccountList());

        AccountList  accountList = new AccountList();
        accountList.setNewList(accounts);

        showGrid(accountList);
    }

    private void showGrid(AccountList accountList) {
        try {
            VBox vBox = new VBox();
            vBox.setSpacing(10);
            vBox.setPadding(new Insets(10,10,10,10));

            ArrayList<Authentication> authentications = authenticationList.getAuthenticationList();
            Collections.sort(authentications);



            for (Authentication authentication : authentications.reversed()) {
                HashMap<String, String> accountDetails = new HashMap<>();

                accountDetails.put("username", authentication.getUsername());
                accountDetails.put("role", authentication.getRole());
                accountDetails.put("lastLoginDate", authentication.getLastLoginDate());
                accountDetails.put("lastLoginTime", authentication.getLastLoginTime());

                Account account = accountList.findAccountByUsername(authentication.getUsername());
                if (account != null) {
                    accountDetails.put("firstName", account.getFirstname());
                    accountDetails.put("lastName", account.getLastname());
                    accountDetails.put("profilePicturePath", account.getProfilePicturePath());
                    if (account.getAccountStatus()) {
                        accountDetails.put("status", "ปกติ");
                    } else {
                        accountDetails.put("status", "ถูกระงับ");
                    }
                } else {
                    accountDetails.put("firstName", "");
                    accountDetails.put("lastName", "");
                    accountDetails.put("status", "");
                    accountDetails.put("profilePicturePath", "");
                }


                FXComponent.addTo(vBox, "account-component", accountDetails);
            }

            accountListScrollPane.setContent(vBox);
            accountListScrollPane.setFitToWidth(true);
            accountListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            accountListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML protected void onBackButton() {
        try{
            FXRouter.goTo("login");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onManageZone() {
        try{
            FXRouter.goTo("main-admin-manage-zone");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onManageStaff() {
        try{
            FXRouter.goTo("main-admin-manage-staff");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @FXML protected void onSettingButton() {
        try {
            FXRouter.goTo("settings", "main-admin-manage-user");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
