package ku.cs.models;

import javafx.fxml.FXML;

import java.util.ArrayList;

public class Staff extends Account{
    private ArrayList<String> zoneList;
    private boolean firstTimeLogin;

    public Staff(String username, String firstName, String lastName, boolean firstTimeLogin) {
        super(username,firstName,lastName);
        this.firstTimeLogin = firstTimeLogin;
        this.zoneList = new ArrayList<>();
        zoneList.add("A");
        zoneList.add("B");
        zoneList.add("C");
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
    public void changeProfile(){

    }
    @FXML
    public String toString() {
        return username + ", " + firstName + ", " + lastName +  ", " + zoneList +  ", " + firstTimeLogin+ ", " + accountStatus;
    }

}
