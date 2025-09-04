package ku.cs.models;

public class Account {
    protected String username;
    protected String firstName;
    protected String lastName;
    protected static String profilePicturePath = "";
    protected boolean accountStatus;

    public Account(){
        this.username = "";
        this.firstName = "";
        this.lastName = "";
        this.accountStatus = true;
    }
    public Account(String username, String firstName, String lastName) {
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountStatus = true;
    }

    
    public void setUsername(String username) {
        this.username = username;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public void setAccountStatus(boolean available) {
        this.accountStatus = available;
    }
    public boolean getAccountStatus() {return accountStatus;}
    public String getUsername() {return username;}
    public String getFirstName() {return firstName;}
    public String getLastName() {return lastName;}

    @Override
    public String toString() {
        return  username + ", " + firstName + ", " + lastName;
    }

}
