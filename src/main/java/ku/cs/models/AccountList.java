package ku.cs.models;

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
            if (account.getUsername().equals(username)) {
                return account;
            }
        }
        return null;
    }

    public void addAccount(String username, String firstName, String lastName) {
        accountList.add(new Account(username, firstName, lastName));
    }


    public ArrayList<Account> getAccountList() {
        return accountList;
    }


}
