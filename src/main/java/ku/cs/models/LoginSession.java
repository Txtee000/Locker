package ku.cs.models;

public class LoginSession {
    private static LoginSession loginSession;
    private Account currentAccount;

    private LoginSession() {}

    public static LoginSession getLoginSession() {
        if (loginSession == null) {
            loginSession = new LoginSession();
            return  loginSession;
        }
        return loginSession;
    }

    public Account getCurrentAccount() {return currentAccount;}

    public void setLoginSession(Account account) {
        currentAccount = account;
    }

    public void removeLoginSession() {
        currentAccount = null;
    }

    public String getCurrentUsername() {
        return currentAccount.getAuthentication().getUsername();
    }


}
