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

    public Account findAccountByFirstname(String firstname) {
        for (Account account : accountList) {
            if (account.getFirstname().equals(firstname)) {
                return account;
            }
        }
        return null;
    }

    public Account findAccountByLastname(String lastname) {
        for (Account account : accountList) {
            if (account.getLastname().equals(lastname)) {
                return account;
            }
        }
        return null;
    }


    public ArrayList<Account> filterByNameAndRole(String name, String role) {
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

    public void removeZoneFromStaff(String zoneName) {
        for (Account account : accountList) {
            if (account.getRole().equals("staff")) {
                Staff staff = (Staff) account;
                staff.removeZone(zoneName);
            }
        }
    }

    public void updateStaffServiceZone(String oldZoneName, String newZoneName) {
        for (Account account : accountList) {
            if (account.getRole().equals("staff")) {
                Staff staff = (Staff) account;
                staff.updateZoneName(oldZoneName, newZoneName);
            }
        }

    }

    public void addAccount(Account account) {
        accountList.add(account);
    }


    public ArrayList<Account> getAccountList() {
        return accountList;
    }


    public int getTotalAccounts() {return accountList.size();}
}
