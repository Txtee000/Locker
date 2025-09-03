package ku.cs.models;

import java.util.ArrayList;
import java.util.Objects;

public class LockerZone {
    private String zoneName;
    private int lockerIdCount;
    private int totalLocker;
    private int availableLocker;
    private int unavailableLocker;
    private ArrayList<Locker> lockerList;
    private ArrayList<Key> keyList;

    public LockerZone(String zoneName) {
        this.zoneName = zoneName;
        this.lockerIdCount = 0;
        this.totalLocker = 0;
        this.availableLocker = 0;
        this.unavailableLocker = 0;
        this.lockerList = new ArrayList<Locker>();
        this.keyList = new ArrayList<Key>();
    }

    public void addLocker(int lockerId, int lockerSize, String lockerType) {
        if (lockerType.equals("digital")) {
            lockerList.add(new Locker(lockerId, lockerSize, lockerType));
        } else if (lockerType.equals("manual")) {
            lockerList.add(new ManualLocker(lockerId, lockerSize, lockerType));
        }

    }

    public void addKey(String passKey, String typeKey){

    }

    public Locker findLockerById(int LcokerId){
        for (Locker locker : lockerList){
            if (locker.getId() == LcokerId){
                return locker;
            }
        }
        return null;
    }

    public void setName(String zoneName) {this.zoneName = zoneName;}

    public String getZoneName() {return zoneName;}
    public int getAvailableLocker() {return availableLocker;}
    public int getUnavailableLocker() {return unavailableLocker;}
    public int getTotalLocker() {return totalLocker;}
    public int getLockerIdCount() {return lockerIdCount;}
    public ArrayList<Locker> getLockerList() {return lockerList;}
    public ArrayList<Key> getKeyList() {return keyList;}

    public ArrayList<Locker> getOwnLockerList(String username) {
        ArrayList<Locker> ownLocker = new ArrayList<>();
        for (Locker locker : lockerList) {
            if (locker.getRequester().equals(username)) {
                ownLocker.add(locker);
            }
        }
        return ownLocker;
    }




}
