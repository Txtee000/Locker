package ku.cs.models;

import jakarta.json.bind.annotation.JsonbPropertyOrder;
import javafx.fxml.FXML;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;


@JsonbPropertyOrder({"role", "username", "password", "lastLoginDate", "lastLoginTime"})
public class Authentication {
    public  static String currentUsername;
    private String username;
    private String password;
    private String role;

    private LocalDate lastLoginDate;
    private LocalTime lastLoginTime;


    public Authentication() {
        this.username = "";
        this.password = "";
        this.role = "";
        this.lastLoginDate = null;
        this.lastLoginTime = null;
    }

    public Authentication(String username, String password, String role){
        this.username = username;
        this.password = password;
        this.role = role;
        lastLoginDate = LocalDate.now();
        lastLoginTime = LocalTime.now();
    }

    public void setUsername(String username){this.username = username;}
    public void setPassword(String password){
        this.password = password;
    }
    public void setRole(String role){this.role = role;}


    public void setLastLoginDate(String lastLoginDate){this.lastLoginDate = LocalDate.parse(lastLoginDate);}
    public void setLastLoginTime(String lastLoginTime){this.lastLoginTime = LocalTime.parse(lastLoginTime);}



    public String getUsername() {return username;}
    public String getPassword() {return password;}
    public String getRole() {return role;}
    public String getLastLoginDate() {return lastLoginDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));}
    public String getLastLoginTime() {return lastLoginTime.format(DateTimeFormatter.ofPattern("HH:mm:ss"));}

    @FXML
    public String toString() {
        return username + ", " + password + ", " + role +  ", " + getLastLoginDate() + ", " + getLastLoginTime();
    }
}
