package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

@JsonbPropertyOrder({"username", "firstname", "lastname", "phoneNumber", "email","accountStatus"})
public class User extends Account {
    private String email;
    private String phoneNumber;

    public User(String username, String firstname, String lastname, String email, String phoneNumber) {
        this(username, firstname, lastname, email, phoneNumber, true);
    }

    @JsonbCreator
    public User(@JsonbProperty("username") String username,
                @JsonbProperty("firstname") String firstname,
                @JsonbProperty("lastname") String lastname,
                @JsonbProperty("email") String email,
                @JsonbProperty("phoneNumber") String phoneNumber,
                @JsonbProperty("accountStatus") boolean accountStatus) {
        super(username, firstname, lastname, accountStatus);
        this.email=email;
        this.phoneNumber=phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @JsonbProperty("email")
    public String getEmail() {
        return email;
    }

    @JsonbProperty("phoneNumber")
    public String getPhoneNumber() {
        return phoneNumber;
    }


}
