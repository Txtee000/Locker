package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;
import javafx.fxml.FXML;

import java.util.ArrayList;

@JsonbPropertyOrder({"username", "firstname", "lastname", "zoneList", "currentZone", "firstTimeLogin","accountStatus"})
public class Staff extends Account{
    private ArrayList<String> zoneList;
    private String currentZone;
    private boolean firstTimeLogin;


    public Staff(String username, String firstname, String lastname, boolean firstTimeLogin) {
        this(username, firstname, lastname, new ArrayList<String>(), "", firstTimeLogin);
    }

    @JsonbCreator
    public Staff(@JsonbProperty("username") String username,
                 @JsonbProperty("firstname") String firstname,
                 @JsonbProperty("lastname") String lastname,
                 @JsonbProperty("zoneList") ArrayList<String> zoneList,
                 @JsonbProperty("currentZone") String currentZone,
                 @JsonbProperty("firstTimeLogin") boolean firstTimeLogin) {

        super(username, firstname, lastname);
        this.firstTimeLogin = firstTimeLogin;
        this.zoneList = zoneList;
        if (!zoneList.isEmpty()){
            this.currentZone = zoneList.get(0);
        }
        else {
            this.currentZone = "";
        }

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
    public void setCurrentZone(String currentZone){
        this.currentZone = currentZone;
    }
    @JsonbProperty("firstTimeLogin")
    public boolean getFirstTimeLogin() {
        return firstTimeLogin;
    }
    @JsonbProperty("zoneList")
    public ArrayList<String> getZoneList(){
        return this.zoneList;
    }
    public void addZone(String zone){
        this.zoneList.add(zone);
    }
    @JsonbProperty("currentZone")
    public String getCurrentZone(){
        return this.currentZone;
    }
    public void removeZone(String zone){
        this.zoneList.remove(zone);
    }
    public void changeFirstName(String newFirstName){
        firstname = newFirstName;
    }
    public void changeLastName(String newLastName){
        lastname = newLastName;
    }
    public void changeUsername(String newUsername){
        username = newUsername;
    }

    public void changeProfile(){


    }
    @FXML
    public String toString() {
        return username + ", " + firstname + ", " + lastname +  ", " + "zone" + "," + currentZone +  ", " + firstTimeLogin+ ", " + accountStatus;
    }

}
