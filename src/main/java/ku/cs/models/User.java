package ku.cs.models;

public class User extends Account {
    private String email;
    private String phoneNumber;
    public User(String username,String firstName,String lastName,String email,String phoneNumber) {
        super(username,firstName,lastName);
        this.email=email;
        this.phoneNumber=phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }


}
