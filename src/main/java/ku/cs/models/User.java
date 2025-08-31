package ku.cs.models;

public class User extends Account {
    private String email;
    private String phoneNumber;
    public User(String username,String firstName,String lastName,String password,String email,String phoneNumber) {
        super(username,password,firstName,lastName,"User");
        this.email=email;
        this.phoneNumber=phoneNumber;
    }

    String getEmail() {
        return email;
    }

    String getPhoneNumber() {
        return phoneNumber;
    }


}
