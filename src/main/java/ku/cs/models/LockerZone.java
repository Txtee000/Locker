package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;
import javafx.fxml.FXML;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;


@JsonbPropertyOrder({"zoneName", "lockerIdCount", "totalLocker", "availableLocker", "unavailableLocker","maintainLocker","lockerList","keyList"})
public class LockerZone {
    private String zoneName;
    private int lockerIdCount;
    private int totalLocker;
    private int availableLocker;
    private int unavailableLocker;
    private int maintainLocker;
    private ArrayList<Locker> lockerList;
    private ArrayList<Key> keyList;



    public LockerZone(String zoneName){
        this(zoneName,
                1,
                0,
                0,
                0,
                0,
                new ArrayList<Locker>(),
                new ArrayList<Key>());
    }

    @JsonbCreator
    public LockerZone(@JsonbProperty("zoneName") String zoneName,
                      @JsonbProperty("lockerIdCount") int lockerIdCount,
                      @JsonbProperty("totalLocker") int totalLocker,
                      @JsonbProperty("availableLocker") int availableLocker,
                      @JsonbProperty("unavailableLocker") int unavailableLocker,
                      @JsonbProperty("maintainLocker") int maintainLocker,
                      @JsonbProperty("lockerList") ArrayList<Locker> lockerList,
                      @JsonbProperty("keyList") ArrayList<Key> keyList){
        this.zoneName = zoneName;
        this.lockerIdCount = lockerIdCount;
        this.totalLocker = totalLocker;
        this.availableLocker = availableLocker;
        this.unavailableLocker = unavailableLocker;
        this.maintainLocker = maintainLocker;
        this.lockerList = lockerList;
        this.keyList = keyList;
    }

    public void addLocker(int lockerSize, String lockerType, String key) {
        if(lockerType == "Digital"){
            lockerList.add(new Locker(lockerIdCount, lockerSize, lockerType, key));
        }
        else{
            lockerList.add(new ManualLocker(lockerIdCount, lockerSize, lockerType, key));
        }
        lockerIdCount++;
        totalLocker++;
        availableLocker++;
    }
    public void addKey(String typeKey, String passKey) {
        keyList.add(new Key(typeKey, passKey));
    }

    public Locker findLockerById(int LockerId){
        for (Locker locker : lockerList){
            if (locker.getId() == LockerId){
                return locker;
            }
        }
        return null;
    }
    public Key findKeyById(String passKey){
        for (Key key : keyList){
            if (key.getPassKey().equals(passKey)){
                return key;
            }
        }
        return null;
    }

    public boolean isKeyExists(String passKey){
        for (Key key : keyList){
            if (key.getPassKey().equals(passKey)){
                return true;
            }
        }
        return false;
    }
    public void updateCountLockerList(){
        availableLocker = 0;
        unavailableLocker = 0;
        maintainLocker = 0;
        for (Locker l : lockerList) {
            int s = l.getStatus();
            if (s == 0) {
                availableLocker++;
            }
            else if (s == 1) {
                unavailableLocker++;
            }
            else if (s == -1) {
                maintainLocker++;
            }
        }
    }


    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public ArrayList<Locker> filterLockerSize(ArrayList<Locker> lockers,int lockerSize){
        ArrayList<Locker> filteredLocker = new  ArrayList<>();
        for(Locker locker : lockers){
            if(locker.getSize() == lockerSize){
                filteredLocker.add(locker);
            }
        }
        return filteredLocker;
    }

    public ArrayList<Locker> filterLockerType(ArrayList<Locker> lockers,String lockerType){
        ArrayList<Locker> filteredLocker = new  ArrayList<>();
        for(Locker locker : lockers){
            if(locker.getTypeLocker().equals(lockerType)){
                filteredLocker.add(locker);
            }
        }
        return filteredLocker;
    }

    public ArrayList<Locker> filterLockerKeyType(ArrayList<Locker> lockers,String lockerKey){
        ArrayList<Locker> filteredLocker = new  ArrayList<>();
        for(Locker locker : lockers){
            if(locker instanceof ManualLocker manualLocker){
                if(manualLocker.getTypeKey().equals(lockerKey)){
                    filteredLocker.add(locker);
                }
            }
        }
        return filteredLocker;
    }

    @JsonbProperty("lockerList")
    public ArrayList<Locker> getLockerList() {return lockerList;}

    @JsonbProperty("keyList")
    public ArrayList<Key> getKeyList() {return keyList;}

    @JsonbProperty("zoneName")
    public String getZoneName() {return zoneName;}

    @JsonbProperty("availableLocker")
    public int getAvailableLocker() {return availableLocker;}

    @JsonbProperty("unavailableLocker")
    public int getUnavailableLocker() {return unavailableLocker;}

    @JsonbProperty("maintainLocker")
    public int getMaintainLocker() {return maintainLocker;}

    @JsonbProperty("totalLocker")
    public int getTotalLocker() {return totalLocker;}

    @JsonbProperty("lockerIdCount")
    public int getLockerIdCount() {return lockerIdCount;}

    public ArrayList<Locker> getOwnLockerList(String username) {
        ArrayList<Locker> ownLocker = new ArrayList<>();
        for (Locker locker : lockerList) {
            if (locker.getRequester().equals(username) && locker.getStatus()==1) {
                ownLocker.add(locker);
            }
        }
        return ownLocker;
    }

    public boolean resetExpiredLocker(LocalDateTime now, DateTimeFormatter formatter){
        boolean check = false;
        for (Locker locker : lockerList) {
            String endDate =  locker.getEndDate();
            if(endDate != null && !endDate.isEmpty()){
                LocalDateTime endDateTime = LocalDateTime.parse(endDate, formatter);
                if(endDateTime.isAfter(now)){
                    resetLockerToDefault(locker);
                    check = true;
                }
            }
        }
        return check;
    }

    public void resetLockerToDefault(Locker locker){
        if(locker instanceof ManualLocker manualLocker){
            String password = manualLocker.getPassKey();
            String typeKey =  manualLocker.getTypeKey();
            for(Key key : keyList){
                if(key.getTYPEKEY().equals(typeKey) && key.getPassKey().equals(password)){
                    key.setLockerId(0);
                    key.setAvailable(true);
                }
            }
        }
        locker.setStatus(0);
        locker.setRequester("");
        locker.setInRequest(false);
        locker.setStartDate("");
        locker.setEndDate("");
        locker.changeItemsPicturePath("/images/defaultImageLocker.png");
    }


    @Override
    public String toString() {
        return zoneName;
    }



}
