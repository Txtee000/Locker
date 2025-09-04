package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;
import javafx.fxml.FXML;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;


@JsonbPropertyOrder({"role", "username", "password", "lastLoginDate", "lastLoginTime"})
public class Authentication implements Comparable<Authentication> {
    public  static String currentUsername;
    private String username;
    private String password;
    private String role;
    private LocalDate lastLoginDate;
    private LocalTime lastLoginTime;


    public Authentication(String username, String password, String role) {
        this(username,
                password,
                role,
                LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"))
        );
    }

    @JsonbCreator
    public Authentication(@JsonbProperty("username") String username,
                          @JsonbProperty("password") String password,
                          @JsonbProperty("role") String role,
                          @JsonbProperty("lastLoginDate") String lastLoginDate,
                          @JsonbProperty("lastLoginTime") String lastLoginTime) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.lastLoginDate = LocalDate.parse(lastLoginDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        this.lastLoginTime = LocalTime.parse(lastLoginTime, DateTimeFormatter.ofPattern("HH:mm:ss"));
    }




    // if new password same as old return false otherwise true and change password
    public boolean changePassword(String password){
        if (!this.password.equals(password)){
            this.password = password;
            return true;
        }
        return false;
    }

    public void recordLogin() {
        lastLoginDate = LocalDate.now();
        lastLoginTime = LocalTime.now().truncatedTo(ChronoUnit.SECONDS);
    }

    @JsonbProperty("username")
    public String getUsername() {return username;}

    @JsonbProperty("password")
    public String getPassword() {return password;}

    @JsonbProperty("role")
    public String getRole() {return role;}

    @JsonbProperty("lastLoginDate")
    public String getLastLoginDate() {return lastLoginDate.toString();}

    @JsonbProperty("lastLoginTime")
    public String getLastLoginTime() {return lastLoginTime.toString();}

    @Override
    public int compareTo(Authentication other) {
        LocalDateTime thisDateTime = this.lastLoginDate.atTime(this.lastLoginTime);
        LocalDateTime otherDateTime = other.lastLoginDate.atTime(other.lastLoginTime);

        if (thisDateTime.isBefore(otherDateTime)) {
            return -1;
        } else if (thisDateTime.isAfter(otherDateTime)) {
            return 1;
        }
        return 0;

    }

    @Override
    public String toString() {
        return username + ", " + password + ", " + role +  ", " + getLastLoginDate() + ", " + getLastLoginTime();
    }


}
