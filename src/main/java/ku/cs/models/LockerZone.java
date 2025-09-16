package ku.cs.models;

import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.locks.Lock;

@JsonbPropertyOrder({"zoneName", "lockerIdCount", "totalLocker", "availableLocker", "unavailableLocker","lockerList","manualLockerList","keyList"})
public class LockerZone {
    private String zoneName;
    private int lockerIdCount;
    private int totalLocker;
    private int availableLocker;
    private int unavailableLocker;
    private ArrayList<Locker> lockerList;
    private ArrayList<ManualLocker> manualLockerList;
    private ArrayList<Key> keyList;

    public LockerZone(@JsonbProperty("zoneName") String zoneName){
        this.zoneName = zoneName;
        this.lockerIdCount = 1;
        this.totalLocker = 0;
        this.availableLocker = 0;
        this.unavailableLocker = 0;
        this.lockerList = new ArrayList<Locker>();
        this.manualLockerList = new ArrayList<ManualLocker>();
        this.keyList = new ArrayList<Key>();
    }
    public LockerZone(){
        this("");
    }

    public void addLocker(int lockerSize, String lockerType, String passKey) {
        lockerList.add(new Locker(lockerIdCount, lockerSize, lockerType, passKey));
        lockerIdCount++;
        totalLocker++;
        availableLocker++;
    }
    public void addLocker(int lockerSize, String lockerType) {
        manualLockerList.add(new ManualLocker(lockerIdCount, lockerSize, lockerType));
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
        for (ManualLocker manualLocker : manualLockerList){
            if (manualLocker.getId() == LockerId){
                return manualLocker;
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

    public ArrayList<ManualLocker> getManualLockerList() {
        return manualLockerList;
    }

    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public void setLockerIdCount(int lockerIdCount) {
        this.lockerIdCount = lockerIdCount;
    }

    public void setTotalLocker(int totalLocker) {
        this.totalLocker = totalLocker;
    }

    public void setAvailableLocker(int availableLocker) {
        this.availableLocker = availableLocker;
    }

    public void setUnavailableLocker(int unavailableLocker) {
        this.unavailableLocker = unavailableLocker;
    }

    public void setLockerList(ArrayList<Locker> lockerList) {
        this.lockerList = lockerList;
    }

    public void setKeyList(ArrayList<Key> keyList) {
        this.keyList = keyList;
    }

    public void setManualLockerList(ArrayList<ManualLocker> manualLockerList) {
        this.manualLockerList = manualLockerList;
    }

    public ArrayList<Locker> getLockerList() {return lockerList;}
    public ArrayList<Key> getKeyList() {return keyList;}
    public String getZoneName() {return zoneName;}
    public int getAvailableLocker() {return availableLocker;}
    public int getUnavailableLocker() {return unavailableLocker;}
    public int getTotalLocker() {return totalLocker;}
    public int getLockerIdCount() {return lockerIdCount;}

    public ArrayList<Locker> getOwnLockerList(String username) {
        ArrayList<Locker> ownLocker = new ArrayList<>();
        for (Locker locker : lockerList) {
            if (locker.getRequester().equals(username)) {
                ownLocker.add(locker);
            }
        }
        return ownLocker;
    }
    @Override
    public String toString() {
        return zoneName;
    }



}
