package ku.cs.models;

public class Account {
    protected String username;
    protected String firstName;
    protected String lastName;
    protected static String profilePicturePath;
    protected boolean accountStatus;

    public Account(String username, String firstName, String lastName) {
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountStatus = true;
        profilePicturePath = "";
    }


    public void setAccountStatus(boolean available) {
        this.accountStatus = available;
    }

    public boolean getAccountStatus() {return accountStatus;}
    public String getUsername() {return username;}
    public String getFirstName() {return firstName;}
    public String getLastName() {return lastName;}

}
