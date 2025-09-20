package ku.cs.services;

import ku.cs.models.Account;
import ku.cs.models.AccountList;

public class AuthenticationService {
    private AccountList accountList;

    public AuthenticationService(AccountList accountList) {
        this.accountList = accountList;
    }

    public boolean loginValidate(String username, String password) {
        Account account = accountList.findAccountByUsername(username);
        if (account != null && account.getAccountStatus()) {
            if (account.getAuthentication().checkPassword(password)) {
                account.getAuthentication().recordLogin();
                return true;
            }
        }
        return false;
    }

    public boolean changePassword(String username, String oldPassword, String newPassword) {
        Account account = accountList.findAccountByUsername(username);
        if (account != null && account.getAuthentication().checkPassword(oldPassword)) {
            account.getAuthentication().changePassword(newPassword);
            return true;
        }
        return false;
    }
}
