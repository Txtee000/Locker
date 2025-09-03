package ku.cs.models;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class AuthenticationList {
    private ArrayList<Authentication> authenticationList;

    public AuthenticationList() {
        authenticationList = new ArrayList<>();
    }

    public void setNewList(ArrayList<Authentication> authenticationList) {
        this.authenticationList = authenticationList;
    }

    public int loginAuthentication(String username, String password) { // for check username and password
        for (Authentication authentication : authenticationList) {
            if (authentication.getUsername().equals(username) && authentication.getPassword().equals(password) ){
                return 1;
            } else if (authentication.getUsername().equals(username) ){
                return -1;
            }
        }
        return 0;
    }

    public void changePassword(String username, String password) {
        for (Authentication authentication : authenticationList) {
            if (authentication.getUsername().equals(username) ){
                authentication.setPassword(password);
            }
        }
    }
    public Authentication findAuthenticationByUsername(String username){
        for (Authentication authentication : authenticationList) {
            if (authentication.getUsername().equals(username)){
                return authentication;
            }
        }
        return null;
    }

    public String login(String username, String password) {
        for (Authentication authentication : authenticationList) {
            if (authentication.getUsername().equals(username) && authentication.getPassword().equals(password)){
                authentication.setLastLoginDate(LocalDate.now().toString());
                authentication.setLastLoginTime(LocalTime.now().toString());
                return authentication.getRole();
            }
        }

        return null;
    }

    public void addAuthentication(String username, String password, String role) {
        authenticationList.add(new Authentication(username, password, role));
    }



    public boolean isUsernameUsed(String username){
        for (Authentication authentication : authenticationList) {
            if (authentication.getUsername().equals(username)){
                return true;
            }
        }

        return false;
    }

    public ArrayList<Authentication> getAuthenticationList() {
        return authenticationList;
    }


}
