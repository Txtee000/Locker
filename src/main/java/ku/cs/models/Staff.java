package ku.cs.models;

import java.util.ArrayList;

public class Staff extends Account{
    private ArrayList<String> zoneList;
    private boolean firstTimeLogin;

    public Staff(String username, String password, String firstName, String lastName) {
        super.(username,password,firstName,lastName,"Staff");
        this.firstTimeLogin = true;
        this.zoneList = new ArrayList<>();
    }
    public void setFirstTimeLogin(){
        firstTimeLogin = false;
    }
    public boolean isFirstTimeLogin() {
        return firstTimeLogin;
    }
    public void addZone(String zone){
        this.zoneList.add(zone);
    }
    public ArrayList<String> getZoneList(){
        return this.zoneList;
    }
    public void removeZone(String zone){
        this.zoneList.remove(zone);
    }
    public void changeFirstName(String newFirstName){
        firstName = newFirstName;
    }
    public void changeLastName(String newLastName){
        lastName = newLastName;
    }
    public void changeUsername(String newUsername){
        username = newUsername;
    }
    public boolean isUsername(String username){
        return this.username.equals(username);
    }
    @Override
    public int changePassword(String currentPassword, String newPassword){
        if(this.password.equals(currentPassword) && !password.equals(newPassword)){
            setFirstTimeLogin(); // set to false
            this.password = newPassword;
            return 0;
        }
        else if(this.password.equals(newPassword)){
            return -1; // newPassword same password
        }
        return 1; // currentPassword is not correct
    }
    public void changeProfile(){

    }

}
