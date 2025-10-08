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

    public boolean loginValidate(String username, String password) {
        Account account = findAccountByUsername(username);
        if (account != null && account.getAccountStatus()) {
            if (account.getAuthentication().checkPassword(password)) {
                account.getAuthentication().recordLogin();
                return true;
            }
        }
        return false;
    }

    public boolean changePassword(String username, String oldPassword, String newPassword) {
        Account account = findAccountByUsername(username);
        if (account != null && account.getAuthentication().checkPassword(oldPassword)) {
            account.getAuthentication().changePassword(newPassword);
            return true;
        }
        return false;
    }


    public Account findAccountByUsername(String username) {
        for (Account account : accountList) {
            if (account.getAuthentication().getUsername().equals(username)) {
                return account;
            }
        }
        return null;
    }

    public ArrayList<Account> filterByName(String name) {
        ArrayList<Account> filteredList = new ArrayList<>();

        for (Account account : accountList) {
            String fullName = account.getFirstname() + " " + account.getLastname();
            if (fullName.toLowerCase().contains(name.toLowerCase())) {
                filteredList.add(account);
            }
        }
        return filteredList;
    }

    public ArrayList<Account> filterByNameAndRole(String name, String role) { // filter by role first and then name
        ArrayList<Account> filteredRole = new ArrayList<>();
        ArrayList<Account> filteredList = new ArrayList<>();

        if (role.equals("all")) {
            filteredRole = accountList;
        } else {
            for (Account account : accountList) {
                if (account.getRole().equals(role)) {
                    filteredRole.add(account);
                }
            }
        }

        if (name.isEmpty()) {return filteredRole;}

        for (Account account : filteredRole) {
            String fullName = account.getFirstname() + " " + account.getLastname();
            if (fullName.toLowerCase().contains(name.toLowerCase())) {
                filteredList.add(account);
            }
        }

        return filteredList;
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


    public int getTotalAccounts() {return accountList.size();}
}
