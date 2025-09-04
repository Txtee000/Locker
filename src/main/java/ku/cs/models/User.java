package ku.cs.models;

import jakarta.json.bind.annotation.JsonbPropertyOrder;

@JsonbPropertyOrder({"username", "firstname", "lastname", "phoneNumber", "email","accountStatus"})
public class User extends Account {
    private String email;
    private String phoneNumber;
    public User(String username,String firstName,String lastName,String email,String phoneNumber) {
        super(username,firstName,lastName);
        this.email=email;
        this.phoneNumber=phoneNumber;
    }
    public User(){
        email="";
        phoneNumber="";
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }


}
