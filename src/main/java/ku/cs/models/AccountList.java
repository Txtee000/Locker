package ku.cs.models;

import java.util.ArrayList;

public class AccountList {
    private ArrayList<Account> accountList;

    public AccountList() {
        accountList = new ArrayList<>();
    }


    public Account findAccountByUsername(String username) {
        for (Account account : accountList) {
            if (account.getUsername().equals(username)) {
                return account;
            }
        }
        return null;
    }


    public ArrayList<Account> getAccountList() {
        return accountList;
    }

    public boolean loginValid(String username, String password) {
        for (Account account : accountList) {
            if (account.getUsername().equals(username) && account.password.equals(password)) {
                return true;
            }
        }

        return false;
    }

}
