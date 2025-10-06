package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;
import javafx.fxml.FXML;

import java.util.ArrayList;

@JsonbPropertyOrder({"zoneList", "currentZone", "firstTimeLogin"})
public class Staff extends Account{
    private ArrayList<String> zoneList;
    private String currentZone;
    private boolean firstTimeLogin;


    public Staff(String username, String password, String firstname, String lastname) {
        this(new Authentication(username, password, true),
                firstname,
                lastname,
                "staff",
                new ArrayList<String>(),
                "",
                true,
                true,
                "/images/defaultPfp.jpg",
                new Setting());

    }

    @JsonbCreator
    public Staff(@JsonbProperty("authentication") Authentication authentication,
                 @JsonbProperty("firstname") String firstname,
                 @JsonbProperty("lastname") String lastname,
                 @JsonbProperty("role") String role,
                 @JsonbProperty("zoneList") ArrayList<String> zoneList,
                 @JsonbProperty("currentZone") String currentZone,
                 @JsonbProperty("firstTimeLogin") boolean firstTimeLogin,
                 @JsonbProperty("accountStatus") boolean accountStatus,
                 @JsonbProperty("profilePicturePath") String profilePicturePath,
                 @JsonbProperty("setting")Setting setting) {

        super(authentication, firstname, lastname, role, accountStatus, profilePicturePath, setting);
        this.firstTimeLogin = firstTimeLogin;
        this.zoneList = zoneList;
        this.currentZone = currentZone;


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
    public void addZone(ArrayList<String> zones){
        this.zoneList.addAll(zones);
    }
    public void replaceZone(ArrayList<String> zones){
        this.zoneList.clear();
        this.zoneList.addAll(zones);
    }

    @JsonbProperty("currentZone")
    public String getCurrentZone(){
        return this.currentZone;
    }
    public void removeZone(String zone){
        this.zoneList.remove(zone);
    }

    public void changeProfile(){


    }



}
