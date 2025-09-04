package ku.cs.models;

import jakarta.json.bind.annotation.JsonbPropertyOrder;
import javafx.fxml.FXML;

import java.util.ArrayList;

@JsonbPropertyOrder({"username", "firstname", "lastname", "zoneList", "firstTimeLogin","accountStatus"})
public class Staff extends Account{
    private ArrayList<String> zoneList;
    private boolean firstTimeLogin;

    public Staff(){
        super();
        this.zoneList = new ArrayList<>();
        this.firstTimeLogin = true;
    }
    public Staff(String username, String firstName, String lastName, boolean firstTimeLogin) {
        super(username,firstName,lastName);
        this.firstTimeLogin = firstTimeLogin;
        this.zoneList = new ArrayList<>();
    }
    public void setZoneList(ArrayList<String> zoneList){
        this.zoneList = zoneList;
    }
    public void setFirstTimeLogin(){
        firstTimeLogin = false;
    }
    public void setFirstTimeLogin(boolean firstTimeLogin){
        this.firstTimeLogin = firstTimeLogin;
    }

    public boolean getFirstTimeLogin() {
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
        return username + ", " + firstName + ", " + lastName +  ", " + "zone" +  ", " + firstTimeLogin+ ", " + accountStatus;
    }

}
