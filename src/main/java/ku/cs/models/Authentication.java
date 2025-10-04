package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Base64;


@JsonbPropertyOrder({ "username", "password", "lastLoginDateTime"})
public class Authentication{
    private String username;
    private String password;
    private String lastLoginDateTime;

    public Authentication(String username, String password) {
        this.username = username;
        this.password = hashPassword(password);
        this.lastLoginDateTime = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS).toString();
    }

    @JsonbCreator
    public Authentication(@JsonbProperty("username") String username,
                          @JsonbProperty("password") String password,
                          @JsonbProperty("lastLoginDateTime") String lastLoginDateTime) {
        this.username = username;
        this.password = password;
        this.lastLoginDateTime = lastLoginDateTime;
    }

    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encodedhash = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            String hashedPassword = Base64.getEncoder().encodeToString(encodedhash);
            password = hashedPassword;
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return  password;
    }
    public void changeUsername(String username){this.username =username;}

    public boolean checkPassword(String password) {
        return hashPassword(password).equals(this.password);
    }

    // if new password same as old return false otherwise true and change password
    public void changePassword(String newPassword) {
        this.password = hashPassword(newPassword);
    }

    public void recordLogin() {
        lastLoginDateTime = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS).toString();
    }

    @JsonbProperty("username")
    public String getUsername() {return username;}

    @JsonbProperty("password")
    public String getPassword() {return password;}

        @JsonbProperty("lastLoginDateTime")
    public String getLastLoginDateTime() {return lastLoginDateTime;}

    @Override
    public String toString() {
        return "Authentication{" +
                "USERNAME='" + username + '\'' +
                ", password='" + password + '\'' +
                ", lastLoginDateTime='" + lastLoginDateTime + '\'' +
                '}';
    }
}
