package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;


@JsonbPropertyOrder({"username", "firstname", "lastname", "accountStatus", "profilePicturePath"})
public class Account {
    private final String USERNAME;
    private String firstname;
    private String lastname;
    private String profilePicturePath;
    private boolean accountStatus;

    public Account( String userName, String firstName, String lastName) {
        this(userName,
                firstName,
                lastName,
                true,
                "");
    }

    @JsonbCreator
    public Account(@JsonbProperty("username") String userName,
                   @JsonbProperty("firstname") String firstName,
                   @JsonbProperty("lastname") String lastName,
                   @JsonbProperty("accountStatus") boolean accountStatus,
                   @JsonbProperty("profilePicturePath") String profilePicturePath) {
        this.USERNAME = userName;
        this.firstname = firstName;
        this.lastname = lastName;
        this.accountStatus = accountStatus;

        if (!profilePicturePath.isEmpty()) {
            this.profilePicturePath = profilePicturePath;
        } else {
            this.profilePicturePath = getClass().getResource("/images/defaultPfp.jpg").toExternalForm();
        }

    }

    public void changeProfilePicture(String profilePicturePath) {
        this.profilePicturePath = profilePicturePath;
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
    public String getUsername() {return USERNAME;}
    @JsonbProperty("firstname")
    public String getFirstname() {return firstname;}
    @JsonbProperty("lastname")
    public String getLastname() {return lastname;}
    @JsonbProperty("profilePicturePath")
    public String getProfilePicturePath() {return profilePicturePath;}

    @Override
    public String toString() {
        return  USERNAME + ", " + firstname + ", " + lastname;
    }

}
