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

            HashMap<String, String> accountDetailes = new HashMap<>();



            for (Authentication authentication : authentications.reversed()) {
                accountDetailes.put("username", authentication.getUsername());
                accountDetailes.put("role", authentication.getRole());
                accountDetailes.put("lastLoginDate", authentication.getLastLoginDate());
                accountDetailes.put("lastLoginTime", authentication.getLastLoginTime());
                Account account = accountList.findAccountByUsername(authentication.getUsername());
                if (account != null) {
                    accountDetailes.put("firstName", account.getFirstName());
                    accountDetailes.put("lastName", account.getLastName());
                    if (account.getAccountStatus()) {
                        accountDetailes.put("status", "ปกติ");
                    } else {
                        accountDetailes.put("status", "ถูกระงับ");
                    }
                } else {
                    accountDetailes.put("firstName", "");
                    accountDetailes.put("lastName", "");
                    accountDetailes.put("status", "");
                }


                FXComponent.addTo(vBox, "account-component", accountDetailes);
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
