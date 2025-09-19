package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;


@JsonbPropertyOrder({"username", "firstname", "lastname", "accountStatus"})
public class Account {
    protected String username;
    protected String firstname;
    protected String lastname;
    protected static String profilePicturePath = "";
    protected boolean accountStatus;

    public Account( String userName, String firstName, String lastName) {
        this(userName,firstName,lastName,true);
    }

    @JsonbCreator
    public Account(@JsonbProperty("username") String userName,
                   @JsonbProperty("firstname") String firstName,
                   @JsonbProperty("lastname") String lastName,
                   @JsonbProperty("accountStatus") boolean accountStatus) {
        this.username = userName;
        this.firstname = firstName;
        this.lastname = lastName;
        this.accountStatus = accountStatus;
    }


    public void setFirstName(String firstName) {
        this.firstname = firstName;
    }
    public void setLastName(String lastName) {
        this.lastname = lastName;
    }
    public void setAccountStatus(boolean available) {
        this.accountStatus = available;
    }

    @JsonbProperty("accountStatus")
    public boolean getAccountStatus() {return accountStatus;}
    @JsonbProperty("username")
    public String getUsername() {return username;}
    @JsonbProperty("firstname")
    public String getFirstname() {return firstname;}
    @JsonbProperty("lastname")
    public String getLastname() {return lastname;}

    @Override
    public String toString() {
        return  username + ", " + firstname + ", " + lastname;
    }

}
