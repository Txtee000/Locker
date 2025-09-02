package ku.cs.models;

import javafx.fxml.FXML;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Authentication {
    public  static String currentUsername;
    private String username;
    private String password;
    private String role;

    private String lastLoginDate;
    private String lastLoginTime;


    public Authentication(String username, String password, String role){
        this.username = username;
        this.password = password;
        this.role = role;
        lastLoginDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));;
        lastLoginTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }

    public Authentication(String username, String password, String role, String lastLoginDate, String lastLoginTime){
        this.username = username;
        this.password = password;
        this.role = role;
        this.lastLoginDate = lastLoginDate;
        this.lastLoginTime = lastLoginTime;
    }

    public void setPassword(String password){
        this.password = password;
    }
    public void updateLoginDate(){this.lastLoginDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));}
    public void updateLastLoginTime(){this.lastLoginTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));}

    public String getUsername() {return username;}
    public String getPassword() {return password;}
    public String getRole() {return role;}
    public String getLastLoginDate() {return lastLoginDate;}
    public String getLastLoginTime() {return lastLoginTime;}

    @FXML
    public String toString() {
        return username + ", " + password + ", " + role +  ", " + lastLoginDate +  ", " + lastLoginTime;
    }
}
