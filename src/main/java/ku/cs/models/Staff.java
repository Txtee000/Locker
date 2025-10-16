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

    public Staff(String username, String password, String firstname, String lastname) {
        this(new Authentication(username, password, true),
                firstname,
                lastname,
                "staff",
                new ArrayList<String>(),
                "",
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
                 @JsonbProperty("accountStatus") boolean accountStatus,
                 @JsonbProperty("profilePicturePath") String profilePicturePath,
                 @JsonbProperty("setting")Setting setting) {

        super(authentication, firstname, lastname, role, accountStatus, profilePicturePath, setting);
        this.zoneList = zoneList;
        this.currentZone = currentZone;


    }

    public void setCurrentZone(String currentZone){
        this.currentZone = currentZone;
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
        if (!zones.contains(this.currentZone)){
            this.currentZone = "";
        }
    }
    public void removeZone(String zoneName){
        this.zoneList.remove(zoneName);
        if (this.currentZone.equals(zoneName)) {
            this.currentZone = "";
        }
    }

    public void updateZoneName(String oldZoneName, String newZoneName) {
        int index = this.zoneList.indexOf(oldZoneName);
        if (index != -1) {
            this.zoneList.set(index, newZoneName);
            if (this.currentZone.equals(oldZoneName)) {
                this.currentZone = newZoneName;
            }
        }
    }

    @JsonbProperty("currentZone")
    public String getCurrentZone(){
        return this.currentZone;
    }
}
