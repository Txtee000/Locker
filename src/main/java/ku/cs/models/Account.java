package ku.cs.models;

import jakarta.json.bind.annotation.*;
import javafx.scene.image.Image;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

@JsonbTypeInfo(key = "type", value = {
        @JsonbSubtype(alias = "account", type = Account.class),
        @JsonbSubtype(alias = "staff", type = Staff.class),
        @JsonbSubtype(alias = "user", type = User.class),
})
@JsonbPropertyOrder({"authentication", "firstname", "lastname", "role","accountStatus", "profilePicturePath","setting"})
public class Account implements Comparable<Account> {
    private String firstname;
    private String lastname;
    private final String ROLE;
    private String profilePicturePath;
    private boolean accountStatus;
    private Authentication authentication;
    private Setting setting;

    public Account(String username, String password, String firstname, String lastname, String role) {
        this(new Authentication(username, password),
                firstname,
                lastname,
                role,
                true,
                "/images/defaultPfp.jpg",
                new Setting()
        );
    }

    @JsonbCreator
    public Account(@JsonbProperty("authentication") Authentication authentication,
                   @JsonbProperty("firstname") String firstname,
                   @JsonbProperty("lastname") String lastname,
                   @JsonbProperty("role") String role,
                   @JsonbProperty("accountStatus") boolean accountStatus,
                   @JsonbProperty("profilePicturePath") String profilePicturePath,
                   @JsonbProperty("setting")Setting setting) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.ROLE = role;
        this.accountStatus = accountStatus;
        this.authentication = authentication;
        this.profilePicturePath = profilePicturePath;
        this.setting = setting;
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

    @JsonbProperty("firstname")
    public String getFirstname() {return firstname;}

    @JsonbProperty("lastname")
    public String getLastname() {return lastname;}

    @JsonbProperty("profilePicturePath")
    public String getProfilePicturePath() {
        return profilePicturePath;
    }

    @JsonbTransient
    public Image getProfileImage() {
        if (profilePicturePath.startsWith("/images/")) {
            return new Image(getClass().getResource(profilePicturePath).toExternalForm());
        } else {
            return new Image("file:"+profilePicturePath);
        }
    }

    @JsonbProperty("role")
    public String getRole() {return ROLE;}

    @JsonbProperty("authentication")
    public Authentication getAuthentication() {return authentication;}

    @JsonbProperty("setting")
    public Setting getSetting() {return setting;}
    @Override
    public String toString() {
        return "Account{" +
                "firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", ROLE='" + ROLE + '\'' +
                ", profilePicturePath='" + profilePicturePath + '\'' +
                ", accountStatus=" + accountStatus +
                ", authentication=" + authentication +
                '}';
    }

    @Override
    public int compareTo(Account o) {
        LocalDateTime thisDateTime = LocalDateTime.parse(this.getAuthentication().getLastLoginDateTime());
        LocalDateTime otherDateTime = LocalDateTime.parse(o.getAuthentication().getLastLoginDateTime());

        if (thisDateTime.isBefore(otherDateTime)) {
            return -1;
        } else if (thisDateTime.isAfter(otherDateTime)) {
            return 1;
        }
        return 0;
    }
}
