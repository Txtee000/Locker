package ku.cs.models;

import java.util.ArrayList;

public class AuthenticationList {
    private ArrayList<Authentication> authenticationList;

    public AuthenticationList() {
        authenticationList = new ArrayList<>();
    }

    public boolean loginAuthentication(String username, String password) {
        for (Authentication authentication : authenticationList) {
            if (authentication.getUsername().equals(username) && authentication.getPassword().equals(password)) {
                return true;
            }
        }

        return false;
    }

    public ArrayList<Authentication> getAuthenticationList() {
        return authenticationList;
    }
}
