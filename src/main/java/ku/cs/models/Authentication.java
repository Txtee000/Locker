package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;


@JsonbPropertyOrder({ "username", "password", "lastLoginDateTime"})
public class Authentication{
    public static String currentUsername;
    private final String USERNAME;
    private String password;
    private String lastLoginDateTime;

    public Authentication(String username, String password) {
        this.USERNAME = username;
        this.password = password;
        this.lastLoginDateTime = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS).toString();
    }

    @JsonbCreator
    public Authentication(@JsonbProperty("username") String username,
                          @JsonbProperty("password") String password,
                          @JsonbProperty("lastLoginDateTime") String lastLoginDateTime) {
        this.USERNAME = username;
        this.password = password;
        this.lastLoginDateTime = lastLoginDateTime;
    }


    public boolean checkPassword(String password) {
        return password.equals(this.password);
    }

    // if new password same as old return false otherwise true and change password
    public void changePassword(String newPassword) {
        this.password = newPassword;
    }

    public void recordLogin() {
        lastLoginDateTime = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS).toString();
    }

    @JsonbProperty("username")
    public String getUsername() {return USERNAME;}

    @JsonbProperty("password")
    public String getPassword() {return password;}

    @JsonbProperty("lastLoginDateTime")
    public String getLastLoginDateTime() {return lastLoginDateTime;}

    @Override
    public String toString() {
        return "Authentication{" +
                "USERNAME='" + USERNAME + '\'' +
                ", password='" + password + '\'' +
                ", lastLoginDateTime='" + lastLoginDateTime + '\'' +
                '}';
    }
}
