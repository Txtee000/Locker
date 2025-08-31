package ku.cs.models;

public class Account {
    protected String username;
    protected String password;
    protected String firstName;
    protected String lastName;
    protected String role;
    protected String lastLoginDate;
    protected static String profilePicturePath;
    protected boolean accountStatus;

    public Account(String username, String password, String firstName, String lastName, String role) {
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.accountStatus = true;
        this.lastLoginDate = "";
        profilePicturePath = "";
    }

    public int changePassword(String currPassword, String newPassword) {
        if (password.equals(currPassword) && !password.equals(newPassword)) { // all correct
            password = newPassword;
            return 0;
        } else if (password.equals(newPassword)) { // password is the same as old password
            return -1;
        }

        return 1; // current password is not correct
    }

    public void setAccountStatus(boolean available) {
        this.accountStatus = available;
    }

    public void setLastLoginDate(String lastLoginDate) {
        this.lastLoginDate = lastLoginDate;
    }

    public boolean getAccountStatus() {return accountStatus;}
    public String getLastLoginDate() {return lastLoginDate;}
    public String getUsername() {return username;}
    public String getFirstName() {return firstName;}
    public String getLastName() {return lastName;}

}
