package ku.cs.models;

import javafx.fxml.FXML;

public class Authentication {
    public  static String currentUsername;
    private String username;
    private String password;
    private String role;


    public Authentication(String username, String password, String role){
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public String getUsername() {return username;}
    public String getPassword() {return password;}
    public String getRole() {return role;}

    @FXML
    public String toString() {
        return username + ", " + password + ", " + role;
    }
}
