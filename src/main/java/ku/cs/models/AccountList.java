package ku.cs.models;

import jakarta.json.bind.annotation.JsonbSubtype;
import jakarta.json.bind.annotation.JsonbTypeInfo;

import java.util.ArrayList;


public class AccountList {
    private ArrayList<Account> accountList;

    public AccountList() {
        accountList = new ArrayList<>();
    }


    public void setNewList(ArrayList<Account> accounts) {
        this.accountList = accounts;
    }

    public Account findAccountByUsername(String username) {
        for (Account account : accountList) {
            if (account.getAuthentication().getUsername().equals(username)) {
                return account;
            }
        }
        return null;
    }

    public void addAccount(String username, String password, String firstname, String lastname, String role) {
        accountList.add(new Account(username, password, firstname, lastname, role));
    }

    public void addAccount(Account account) {
        accountList.add(account);
    }


    public ArrayList<Account> getAccountList() {
        return accountList;
    }

    public ArrayList<Staff> getStaffList() {
        ArrayList<Staff> staffList = new ArrayList<>();
        for (Account account : accountList) {
            if (account instanceof  Staff) {
                staffList.add((Staff) account);
            }
        }
        return staffList;
    }

    public ArrayList<User> getUserList() {
        ArrayList<User> userList = new ArrayList<>();
        for (Account account : accountList) {
            if (account instanceof  User) {
                userList.add((User) account);
            }
        }
        return userList;
    }


}
