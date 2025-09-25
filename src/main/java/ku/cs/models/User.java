package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

@JsonbPropertyOrder({ "phoneNumber", "email"})
public class User extends Account {
    private String email;
    private String phoneNumber;

    public User(String username, String password, String firstname, String lastname, String email, String phoneNumber) {
        this(new Authentication(username,password),
                firstname,
                lastname,
                "user",
                true,
                "/images/defaultPfp.jpg",
                email,
                phoneNumber,
                new Setting());
    }

    @JsonbCreator
    public User(@JsonbProperty("authentication") Authentication authentication,
                @JsonbProperty("firstname") String firstname,
                @JsonbProperty("lastname") String lastname,
                @JsonbProperty("role") String role,
                @JsonbProperty("accountStatus") boolean accountStatus,
                @JsonbProperty("profilePicturePath") String profilePicturePath,
                @JsonbProperty("email") String email,
                @JsonbProperty("phoneNumber") String phoneNumber,
                @JsonbProperty("Setting")Setting setting) {
        super(authentication, firstname, lastname, role, accountStatus, profilePicturePath,setting);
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
